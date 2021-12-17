package tj.abad.duobtms.sync;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tj.abad.duobtms.database.repository.*;
import tj.abad.duobtms.dto.CargoDto;
import tj.abad.duobtms.dto.IncomeCargoDto;
import tj.abad.duobtms.mapper.IncomeCargoMapper;
import tj.abad.duobtms.request.application.ApplicationCargoIssueRequest;
import tj.abad.duobtms.response.application.ApplicationCargoIssueSyncResponse;
import tj.abad.duobtms.service.ApplicationService;
import tj.abad.duobtms.sync.projection.*;

import javax.persistence.EntityNotFoundException;
import java.time.Clock;
import java.time.Instant;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@RequiredArgsConstructor
@Service
public class SyncService {

    private final IncomeCargoMapper incomeCargoMapper;

    private final WarehouseRepository warehouseRepository;

    private final ProviderRepository providerRepository;

    private final ProductRepository productRepository;

    private final CargoTypeRepository cargoTypeRepository;

    private final CustomCodeRepository customCodeRepository;

    private final TariffRepository tariffRepository;

    private final ClientRepository clientRepository;

    private final IncomeCargoRepository incomeCargoRepository;

    private final CargoRepository cargoRepository;

    private final RoadRepository roadRepository;

    private final ApplicationService applicationService;

    public List<WarehouseProjection> getAllNewWarehouses(Long lastPoint) {
        return warehouseRepository.findAllByUpdatedDateAfter(convertToLocalDateTime(lastPoint));
    }

    public List<ProviderProjection> getAllNewProviders(Long lastPoint) {
        return providerRepository.findAllByUpdatedDateAfter(convertToLocalDateTime(lastPoint));
    }


    public List<ProductProjection> getAllNewProducts(Long lastPoint) {
        return productRepository.findAllByUpdatedDateAfter(convertToLocalDateTime(lastPoint));
    }

    public List<CargoTypeProjection> getAllNewCargoTypes(Long lastPoint) {
        return cargoTypeRepository.findAllByUpdatedDateAfter(convertToLocalDateTime(lastPoint));
    }

    public List<CustomsCodeProjection> getAllNewCustomsCodes(Long lastPoint) {
        return customCodeRepository.findAllByUpdatedDateAfter(convertToLocalDateTime(lastPoint));
    }

    public List<TariffProjection> getAllNewTariffs(Long lastPoint) {
        return tariffRepository.findAllByUpdatedDateAfter(convertToLocalDateTime(lastPoint));
    }

    public List<ClientProjection> getAllNewClients(Long lastPoint) {
        return clientRepository.findAllByUpdatedDateAfter(convertToLocalDateTime(lastPoint));
    }

    public List<RoadSyncProjection> getAllNewRoads(Long lastPoint) {
        return roadRepository.findAllByUpdatedDateAfter(convertToLocalDateTime(lastPoint));
    }

    public List<IncomeCargoProjection> getAllIncomeCargos(Long lastPoint) {
        return incomeCargoRepository.findAllBySyncDateIsGreaterThan(lastPoint);
    }

    public List<CargoProjection> getAllNewCargos(Long lastPoint, Long warehouseId) {
        return cargoRepository.findAllByWarehouseIdAndSyncDateIsGreaterThan(warehouseId, lastPoint);
    }

    @Transactional
    public void deleteCargo(String syncId) {
        var cargo = cargoRepository.findBySyncId(syncId)
                .orElseThrow(() -> new EntityNotFoundException("Груз " + syncId + "не найден"));
        var incomeCargo = cargo.getIncomeCargo();
        if (incomeCargo.isGroupCargo()) {
            incomeCargo.setQtyInGroup(incomeCargo.getQtyInGroup() - 1);
            incomeCargoRepository.save(incomeCargo);
        } else {
            incomeCargoRepository.delete(incomeCargo);
        }
        cargoRepository.delete(cargo);
    }


    private LocalDateTime convertToLocalDateTime(Long lastPoint) {
        var localDateTime = Instant.ofEpochMilli(lastPoint).atZone(Clock.systemUTC().getZone()).toLocalDateTime();
        return localDateTime;
    }

    @Transactional
    public List<IncomeCargoResponse> saveNewIncomeCargos(List<IncomeCargoDto> icDtos) {
        var icResponses = new ArrayList<IncomeCargoResponse>();
        for (IncomeCargoDto icDto : icDtos) {
            var entity = incomeCargoMapper.toEntity(icDto);
            var tepm = incomeCargoRepository.save(entity);
            icResponses.add(incomeCargoMapper.toDto(tepm));
        }
        return icResponses;
    }

    @Transactional
    public void updateIncomeCargo(IncomeCargoDto icDto) {
        var oldIncomeCargo = incomeCargoRepository.findBySyncId(icDto.getId())
                .orElseThrow(() -> new EntityNotFoundException("Груз " + icDto.getId() + "не найден"));
        incomeCargoRepository.save(incomeCargoMapper.applyIncomeCargo(icDto, oldIncomeCargo));
    }

    @Transactional
    public void updateCargo(CargoDto cargoDto) {
        var oldCargo = cargoRepository.findBySyncId(cargoDto.getId())
                .orElseThrow(() -> new EntityNotFoundException("Груз " + cargoDto.getBarcode() + "не найден"));
        var updated = cargoRepository.save(incomeCargoMapper.applyCargo(cargoDto, oldCargo));
        var incomeCargo = updated.getIncomeCargo();
        incomeCargo.setSyncDate(updated.getSyncDate());
    }

    @Transactional
    public Long createApplicationCargoIssue(ApplicationCargoIssueRequest applicationRequest) {
        return applicationService.createCargoIssue(applicationRequest);
    }

    @Transactional
    public String updateApplicationCargoIssue(ApplicationCargoIssueRequest applicationRequest) {
        return applicationService.updateApplicationCargoIssue(applicationRequest);
    }

    @Transactional(readOnly = true)
    public List<ApplicationCargoIssueSyncResponse> getAllCargoIssues(Long syncDate) {
        return applicationService.getAllByCargoIssueAndSyncDate(syncDate);
    }
}
