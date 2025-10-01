package tj.abad.duobtms.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tj.abad.duobtms.database.model.CargoStatus;
import tj.abad.duobtms.database.projection.ClientOptionProjection;
import tj.abad.duobtms.database.repository.*;
import tj.abad.duobtms.database.specification.ClientSpecification;
import tj.abad.duobtms.dto.ClientDto;
import tj.abad.duobtms.exception.DuobTmsException;
import tj.abad.duobtms.mapper.ClientMapper;
import tj.abad.duobtms.request.GetAllRequestParams;
import tj.abad.duobtms.response.ClientCargosProjection;
import tj.abad.duobtms.response.ClientReconciliationProjectionImpl;
import tj.abad.duobtms.response.TotalCargoResponse;
import tj.abad.duobtms.service.ClientService;
import tj.abad.duobtms.utils.SessionUtils;

import javax.persistence.EntityNotFoundException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Objects;
import java.util.Set;

import static tj.abad.duobtms.database.model.CargoStatus.*;

@Service
@RequiredArgsConstructor
public class ClientServiceImpl implements ClientService {
    private final ClientRepository clientRepository;
    private final ClientMapper clientMapper;
    private final UserRepository userRepository;
    private final BCryptPasswordEncoder bCryptPasswordEncoder;
    private final RoleRepository roleRepository;
    private final IncomeCargoRepository incomeCargoRepository;
    private final ClientCreditRepository clientCreditRepository;

    @Override
    public ClientDto save(ClientDto dto) throws DuplicateKeyException {
        var client = clientMapper.clientDtoToClient(dto);
        if (dto.getPassword() != null) {
            client.setPassword(bCryptPasswordEncoder.encode(dto.getPassword()));
        }
        if (userRepository.findByUsername(dto.getUsername()) != null) {
            throw new DuplicateKeyException(dto.getUsername());
        }
        if (userRepository.findByCode(dto.getCode()) != null) {
            throw new DuplicateKeyException(dto.getUsername());
        }
        client.setRoles(Set.copyOf(roleRepository.findByName("CLIENT")));
        return clientMapper.clientToClientDto(clientRepository.save(client));
    }

    @Override
    public ClientDto update(ClientDto dto) throws DuplicateKeyException {
        var newClient = clientMapper.apply(dto, clientRepository.getById(dto.getId()));
        if (dto.getPassword() != null) {
            newClient.setPassword(bCryptPasswordEncoder.encode(dto.getPassword()));
        }
        if (userRepository.findByUsernameAndIdNotIn(dto.getUsername(), List.of(dto.getId())) != null) {
            throw new DuplicateKeyException(dto.getUsername());
        }
        if (userRepository.findByCodeAndIdNotIn(dto.getCode(), List.of(dto.getId())) != null) {
            throw new DuplicateKeyException(dto.getUsername());
        }
        return clientMapper.clientToClientDto(clientRepository.save(newClient));
    }

    @Override
    public void delete(Long id) {
        clientRepository.deleteById(id);
    }

    @Override
    public Page<ClientDto> getAll(GetAllRequestParams requestParams) {
        var clients = clientRepository.findAll(ClientSpecification.getSpecification(requestParams), requestParams.page());
        var clientsDtoList = clients.map(clientMapper::clientToClientDto);
        for (ClientDto clientDto : clientsDtoList) {
            if (SessionUtils.isAdmin(Objects.requireNonNull(SessionUtils.currentUser()))) {
                clientDto.setUnconfirmedCredit(clientCreditRepository.findAllAdminUnconfirmedCredits(clientDto.getId()));
            } else if (Objects.requireNonNull(SessionUtils.currentEmployee()).getRoles().stream().anyMatch(u -> u.getName().equals("CASHIER"))) {
                clientDto.setUnconfirmedCredit(clientCreditRepository.findAllCashierUnconfirmedCreditsByClientIdAndWarehouseId(clientDto.getId(), Objects.requireNonNull(SessionUtils.currentEmployee()).getWarehouse().getId()));
            }

            clientDto.setPlaceNumber(clientRepository.findPlaceNumber(clientDto.getId(), List.of(CargoStatus.ISSUED, CargoStatus.RETURNED)));
            clientDto.setAmount(clientRepository.amountOfCargos(clientDto.getId(), List.of(CargoStatus.ISSUED.name(), CargoStatus.RETURNED.name()))
                    .orElse(BigDecimal.ZERO).setScale(2, RoundingMode.HALF_EVEN).doubleValue());
        }
        return clientsDtoList;
    }

    @Override
    public ClientDto getById(Long clientId) {
        var client = clientMapper.clientToClientDto(clientRepository.getById(clientId));
        if (SessionUtils.isAdmin(Objects.requireNonNull(SessionUtils.currentUser()))) {
            client.setUnconfirmedCredit(clientCreditRepository.findAllAdminUnconfirmedCredits(client.getId()));
        } else if (SessionUtils.isEmployee(Objects.requireNonNull(SessionUtils.currentUser())) && Objects.requireNonNull(SessionUtils.currentEmployee()).getRoles().stream().anyMatch(u -> u.getName().equals("CASHIER"))) {
            client.setUnconfirmedCredit(clientCreditRepository.findAllCashierUnconfirmedCreditsByClientIdAndWarehouseId(client.getId(), Objects.requireNonNull(SessionUtils.currentEmployee()).getWarehouse().getId()));
        } else if (SessionUtils.isClient(Objects.requireNonNull(SessionUtils.currentUser()))) {
            var admin = clientCreditRepository.findAllAdminUnconfirmedCredits(client.getId());
            var cashier = clientCreditRepository.findAllCashierUnconfirmedCredits(client.getId());
            client.setUnconfirmedCredit(admin + cashier);
        }
        return client;
    }

    @Override
    public BigDecimal getBalance(Long clientId) {
        return clientRepository.getBalanceById(clientId).setScale(2, RoundingMode.HALF_EVEN);
    }

    @Transactional(readOnly = true)
    @Override
    public Page<ClientCargosProjection> getAllIncomeCargos(GetAllRequestParams requestParams) {
        var cargoStatus = String.valueOf(requestParams.getExtraParams().get("cargoStatus"));
        var from = requestParams.parsedFrom();
        var to = requestParams.parsedTo();
        var barcode = String.valueOf(requestParams.getExtraParams().get("barcode"));

        if (cargoStatus.equals("ACTIVE")) {
            return barcode.equals("") ? incomeCargoRepository.findAllByClientIdAndCargoStatus(Objects.requireNonNull(SessionUtils.currentClient()).getId(), from, to, List.of(ARRIVED, ONROAD, FORMALIZED), requestParams.page())
                    : incomeCargoRepository.findAllByClientIdAndCargoStatusAndBarcode(Objects.requireNonNull(SessionUtils.currentClient()).getId(), barcode, from, to, List.of(ARRIVED, ONROAD, FORMALIZED), requestParams.page());
        } else if (cargoStatus.equals("RETURNED")) {
            return barcode.equals("") ? incomeCargoRepository.findAllByClientIdAndCargoStatus(Objects.requireNonNull(SessionUtils.currentClient()).getId(), from, to, List.of(RETURNED), requestParams.page())
                    : incomeCargoRepository.findAllByClientIdAndCargoStatusAndBarcode(Objects.requireNonNull(SessionUtils.currentClient()).getId(), barcode, from, to, List.of(RETURNED), requestParams.page());
        } else {
            return barcode.equals("") ? incomeCargoRepository.findAllByClientIdAndCargoStatus(Objects.requireNonNull(SessionUtils.currentClient()).getId(), from, to, List.of(ISSUED), requestParams.page())
                    : incomeCargoRepository.findAllByClientIdAndCargoStatusAndBarcode(Objects.requireNonNull(SessionUtils.currentClient()).getId(), barcode, from, to, List.of(ISSUED), requestParams.page());
        }
    }

    @Override
    public Page<ClientCargosProjection> getAllIncomeCargosByClientId(Long clientId, GetAllRequestParams requestParams) {
        var from = requestParams.parsedFrom();
        var to = requestParams.parsedTo();
        var cargoStatus = String.valueOf(requestParams.getExtraParams().get("cargoStatus"));
        var barcode = String.valueOf(requestParams.getExtraParams().get("barcode"));
        if (cargoStatus.equals("ACTIVE")) {
            return barcode.equals("") ? incomeCargoRepository.findAllByClientIdAndCargoStatus(clientId, from, to, List.of(ARRIVED, ONROAD, FORMALIZED), requestParams.page())
                    : incomeCargoRepository.findAllByClientIdAndCargoStatusAndBarcode(clientId, barcode, from, to, List.of(ARRIVED, ONROAD, FORMALIZED), requestParams.page());
        } else if (cargoStatus.equals("RETURNED")) {
            return barcode.equals("") ? incomeCargoRepository.findAllByClientIdAndCargoStatus(clientId, from, to, List.of(RETURNED), requestParams.page())
                    : incomeCargoRepository.findAllByClientIdAndCargoStatusAndBarcode(clientId, barcode, from, to, List.of(RETURNED), requestParams.page());
        } else {
            return barcode.equals("") ? incomeCargoRepository.findAllByClientIdAndCargoStatus(clientId, from, to, List.of(ISSUED), requestParams.page())
                    : incomeCargoRepository.findAllByClientIdAndCargoStatusAndBarcode(clientId, barcode, from, to, List.of(ISSUED), requestParams.page());
        }
    }

    @Override
    public TotalCargoResponse getTotalOfCargo(Long id, GetAllRequestParams requestParams) {
        var client = clientRepository.findById(id).orElseThrow(() ->
                new EntityNotFoundException("Клиент с таким идентификатор не найден"));
        requestParams.getExtraParams().put("clientCode", client.getCode());
        return incomeCargoRepository.getTotalOfCargos(requestParams);
    }

    @Transactional(readOnly = true)
    @Override
    public Page<ClientReconciliationProjectionImpl> getClientReconciliation(Long clientId, GetAllRequestParams requestParams) throws DuobTmsException {
        try {
            var projection =
                    clientRepository.getClientReconciliation(clientId,
                            new SimpleDateFormat("yyyy-MM-dd").parse(requestParams.getStartDate()),
                            new SimpleDateFormat("yyyy-MM-dd").parse(requestParams.getEndDate()),
                            PageRequest.of(requestParams.getPage() - 1, requestParams.getSize()));
            var projectionImpl = projection.map(ClientReconciliationProjectionImpl::new);
            var last = 0.0;
            var lastQuantity = 0.0;
            for (ClientReconciliationProjectionImpl item : projectionImpl) {
                item.setIncome(Long.valueOf((Math.round(item.getIncome() * 100))).doubleValue() / 100);
                item.setOutcome(item.getOutcome().setScale(2, RoundingMode.HALF_EVEN));
                item.setBalance(Long.valueOf(Math.round((last + item.getIncome() - item.getOutcome().doubleValue()) * 100)).doubleValue() / 100);
                item.setBalanceQuantity(lastQuantity + item.getIncomeQuantity() - item.getOutcomeQuantity());
                last += item.getIncome() - item.getOutcome().doubleValue();
                lastQuantity += item.getIncomeQuantity() - item.getOutcomeQuantity();
            }
            return projectionImpl;
        } catch (ParseException exception) {
            throw new DuobTmsException("Невозможно форматировать дату", exception);
        }
    }

    @Override
    public List<ClientOptionProjection> getAll() {
        return clientRepository.findBy(ClientOptionProjection.class);
    }
}
