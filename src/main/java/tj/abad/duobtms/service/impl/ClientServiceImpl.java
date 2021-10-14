package tj.abad.duobtms.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import tj.abad.duobtms.database.projection.ClientOptionProjection;
import tj.abad.duobtms.database.repository.ClientRepository;
import tj.abad.duobtms.database.repository.IncomeCargoRepository;
import tj.abad.duobtms.database.repository.RoleRepository;
import tj.abad.duobtms.database.repository.UserRepository;
import tj.abad.duobtms.database.specification.ClientSpecification;
import tj.abad.duobtms.dto.ClientDto;
import tj.abad.duobtms.exception.DuplicateException;
import tj.abad.duobtms.mapper.ClientMapper;
import tj.abad.duobtms.request.GetAllRequestParams;
import tj.abad.duobtms.response.ClientCargosProjection;
import tj.abad.duobtms.service.ClientService;
import tj.abad.duobtms.utils.ClientUtils;
import tj.abad.duobtms.utils.SessionUtils;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class ClientServiceImpl implements ClientService {
    private final ClientRepository clientRepository;
    private final ClientMapper clientMapper;
    private final UserRepository userRepository;
    private final BCryptPasswordEncoder bCryptPasswordEncoder;
    private final RoleRepository roleRepository;
    private final IncomeCargoRepository incomeCargoRepository;

    @Override
    public ClientDto save(ClientDto dto) throws DuplicateException {
        var client = clientMapper.clientDtoToClient(dto);
        if (dto.getPassword() != null) {
            client.setPassword(bCryptPasswordEncoder.encode(dto.getPassword()));
        }
        if (userRepository.findByUsername(dto.getUsername()) != null) {
            throw new DuplicateException(dto.getUsername(), null, null);
        }
        if (userRepository.findByCode(dto.getCode()) != null) {
            throw new DuplicateException(null, dto.getCode(), null);
        }
        client.setRoles(Set.copyOf(roleRepository.findByName("CLIENT")));
        return clientMapper.clientToClientDto(clientRepository.save(client));
    }

    @Override
    public ClientDto update(ClientDto dto) throws DuplicateException {
        var newClient = clientMapper.apply(dto, clientRepository.getById(dto.getId()));
        if (dto.getPassword() != null) {
            newClient.setPassword(bCryptPasswordEncoder.encode(dto.getPassword()));
        }
        if (userRepository.findByUsernameAndIdNotIn(dto.getUsername(), List.of(dto.getId())) != null) {
            throw new DuplicateException(dto.getUsername(), null, null);
        }
        if (userRepository.findByCodeAndIdNotIn(dto.getCode(), List.of(dto.getId())) != null) {
            throw new DuplicateException(null, dto.getCode(), null);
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
            clientDto.setPlaceNumber(clientRepository.findPlaceNumber(clientDto.getId()));
        }
        return clientsDtoList;
    }

    @Override
    public ClientDto getById(Long clientId) {
        return clientMapper.clientToClientDto(clientRepository.getById(clientId));
    }

    @Override
    public BigDecimal getBalance(Long clientId) {
        return clientRepository.getBalanceById(clientId).setScale(2, RoundingMode.HALF_EVEN);
    }

    @Override
    public Page<ClientCargosProjection> getAllIncomeCargos(GetAllRequestParams requestParams) {
        return incomeCargoRepository.findAllByClient(SessionUtils.currentClient(), requestParams.page());
    }

    @Override
    public Page<ClientCargosProjection> getAllIncomeCargosByClientId(Long clientId,GetAllRequestParams requestParams) {
        return incomeCargoRepository.findAllByClient(clientRepository.getById(clientId), requestParams.page());
    }

    @Override
    public List<ClientOptionProjection> getAll() {
        return clientRepository.findBy(ClientOptionProjection.class);
    }
}
