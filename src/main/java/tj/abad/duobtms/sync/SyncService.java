package tj.abad.duobtms.sync;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tj.abad.duobtms.database.model.CargoStatus;
import tj.abad.duobtms.database.model.IncomeCargo;
import tj.abad.duobtms.database.model.RoadStatus;
import tj.abad.duobtms.database.repository.*;
import tj.abad.duobtms.dto.CargoDto;
import tj.abad.duobtms.dto.IncomeCargoDto;
import tj.abad.duobtms.dto.IncomeCargoHistoryDto;
import tj.abad.duobtms.mapper.IncomeCargoMapper;
import tj.abad.duobtms.request.application.ApplicationCargoIssueRequest;
import tj.abad.duobtms.response.application.ApplicationCargoIssueSyncResponse;
import tj.abad.duobtms.service.ApplicationService;
import tj.abad.duobtms.sync.projection.*;
import tj.abad.duobtms.utils.CargoCalculations;

import javax.persistence.EntityNotFoundException;
import java.time.Clock;
import java.time.Instant;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import static tj.abad.duobtms.service.impl.WarehouseServiceImpl.round;

@Transactional
@RequiredArgsConstructor
@Service
public class SyncService {
    public static final int PAGE_SIZE_OF_CARGO = 500;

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

    private final CargoStorageRepository cargoStorageRepository;

    private final CargoCalculations cargoCalculations;

    @Transactional(readOnly = true)
    public List<CargoStorageProjection> getAllCargoStorages(Long lastPoint) {
        return cargoStorageRepository.findAllByUpdatedDateAfter(convertToLocalDateTime(lastPoint));
    }

    @Transactional(readOnly = true)
    public List<WarehouseProjection> getAllNewWarehouses(Long lastPoint) {
        return warehouseRepository.findAllByUpdatedDateAfter(convertToLocalDateTime(lastPoint));
    }

    @Transactional(readOnly = true)
    public List<ProviderProjection> getAllNewProviders(Long lastPoint) {
        return providerRepository.findAllByUpdatedDateAfter(convertToLocalDateTime(lastPoint));
    }

    @Transactional(readOnly = true)
    public List<ProductProjection> getAllNewProducts(Long lastPoint) {
        return productRepository.findAllByUpdatedDateAfter(convertToLocalDateTime(lastPoint));
    }

    @Transactional(readOnly = true)
    public List<CargoTypeProjection> getAllNewCargoTypes(Long lastPoint) {
        return cargoTypeRepository.findAllByUpdatedDateAfter(convertToLocalDateTime(lastPoint));
    }

    @Transactional(readOnly = true)
    public List<CustomsCodeProjection> getAllNewCustomsCodes(Long lastPoint) {
        return customCodeRepository.findAllByUpdatedDateAfter(convertToLocalDateTime(lastPoint));
    }

    @Transactional(readOnly = true)
    public List<TariffProjection> getAllNewTariffs(Long lastPoint) {
        return tariffRepository.findAllByUpdatedDateAfter(convertToLocalDateTime(lastPoint));
    }

    @Transactional(readOnly = true)
    public List<ClientProjection> getAllNewClients(Long lastPoint) {
        return clientRepository.findAllByUpdatedDateAfter(convertToLocalDateTime(lastPoint));
    }

    @Transactional(readOnly = true)
    public List<RoadSyncProjection> getAllNewRoads(Long lastPoint) {
        if (lastPoint != null && lastPoint == 0L) {
            roadRepository.findAllByFirstTime(convertToLocalDateTime(lastPoint));
        }
        return roadRepository.findAllByUpdatedDateAfter(convertToLocalDateTime(lastPoint));
    }

    public void changeStatusRoad(Long id) {
        var road = roadRepository.getOnlyStatusById(id).orElseThrow(
                () -> new EntityNotFoundException("Road not found"));
        var status = (RoadStatus) road.get("status");
        if (status.equals(RoadStatus.LOADED)) {
            status = RoadStatus.ACTIVE;

        } else if (status.equals(RoadStatus.ACTIVE)) {
            status = RoadStatus.LOADED;
        } else {
            throw new IllegalArgumentException("При этом статусе, невозможно изменить");
        }
        roadRepository.changeStatus(id, LocalDateTime.now(), status);
    }

    @Transactional(readOnly = true)
    public int getCountOfIncomeCargo(Long lastPoint) {
        var qty = incomeCargoRepository.countBySyncDateIsGreaterThan(lastPoint);
        return (int) Math.ceil((double) qty / (double) PAGE_SIZE_OF_CARGO);
    }

    @Transactional(readOnly = true)
    public List<IncomeCargoSyncProjection> getAllIncomeCargos(Long lastPoint, int page) {
        if (lastPoint != null && lastPoint == 0L) {
            return incomeCargoRepository.findAllByFirstTime(lastPoint, PageRequest.of(page - 1, PAGE_SIZE_OF_CARGO, Sort.by("sync_date")))
                    .getContent();
        } else
            return incomeCargoRepository.findAllBySyncDateIsGreaterThan(lastPoint, PageRequest.of(page - 1, PAGE_SIZE_OF_CARGO, Sort.by("sync_date")))
                    .getContent();
    }

    @Transactional(readOnly = true)
    public List<IncomeCargoHistoryDto> getIncomeCargoHistory(Long id) {
        List<IncomeCargo> historyList = new ArrayList<>();

        incomeCargoRepository.findRevisions(id).get().forEach(x -> {
            historyList.add(x.getEntity());
        });

        return historyList.stream().
                map(e -> {
                    var temp = incomeCargoMapper.toHistoryDto(e);
                    temp.setTotalVolume(round(e.getTotalVolume(), 3));
                    temp.getCargos().addAll(incomeCargoMapper.toHistoryCargoDtos(cargoRepository.findByIncomeCargoId(e.getId())));
                    return temp;
                }).collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<CargoSyncProjection> getAllNewCargos(Long lastPoint, int page) {
        if (lastPoint != null && lastPoint == 0L) {
            return cargoRepository.findAllByFirstTime(lastPoint, PageRequest.of(page - 1, PAGE_SIZE_OF_CARGO, Sort.by("sync_date")))
                    .getContent();
        } else
            return cargoRepository.findAllBySyncDateIsGreaterThan(lastPoint, PageRequest.of(page - 1, PAGE_SIZE_OF_CARGO, Sort.by("sync_date")))
                    .getContent();
    }

    @Transactional(readOnly = true)
    public Long getCountOfCargo(Long lastPoint) {
        var qty = cargoRepository.countBySyncDateIsGreaterThan(lastPoint);
        return (long) Math.ceil((double) qty / (double) PAGE_SIZE_OF_CARGO);
    }

    private LocalDateTime convertToLocalDateTime(Long lastPoint) {
        var localDateTime = Instant.ofEpochMilli(lastPoint).atZone(Clock.systemUTC().getZone()).toLocalDateTime();
        return localDateTime;
    }

    public Long saveNewIncomeCargos(IncomeCargoDto icDto) {
        var entity = incomeCargoMapper.toEntity(icDto);
        var saved = incomeCargoRepository.save(entity);
        return saved.getId();
    }

    public void updateIncomeCargo(IncomeCargoDto icDto) {
        var oldIncomeCargo = incomeCargoRepository.findBySyncId(icDto.getId())
                .orElseThrow(() -> new EntityNotFoundException("Груз " + icDto.getId() + "не найден"));
        var entity = incomeCargoMapper.applyIncomeCargo(icDto, oldIncomeCargo);
        if (entity.isDeleted()) entity.setArchived(true);
        incomeCargoRepository.save(entity);
    }

    public void updateCargo(CargoDto cargoDto) {
        var oldCargo = cargoRepository.findBySyncId(cargoDto.getId())
                .orElseThrow(() -> new EntityNotFoundException("Груз " + cargoDto.getBarcode() + "не найден"));
        var entity = incomeCargoMapper.applyCargo(cargoDto, oldCargo);
        if (entity.isDeleted()) {
            entity.setArchived(true);
        } else if (entity.getStatus().equals(CargoStatus.RETURNED) || entity.getStatus().equals(CargoStatus.ISSUED)) {
            if (entity.getIncomeCargo().isGroupCargo()) {
                var iCargo = entity.getIncomeCargo();

                if (iCargo.getCargos().stream().allMatch(e -> e.getStatus().equals(CargoStatus.RETURNED) || e.getStatus().equals(CargoStatus.ISSUED))) {
                    iCargo.setArchived(true);
                    incomeCargoRepository.save(iCargo);
                }

            } else entity.setArchived(true);

        } else cargoRepository.save(entity);
    }

    public Long createApplicationCargoIssue(ApplicationCargoIssueRequest applicationRequest) {
        return applicationService.createCargoIssue(applicationRequest);
    }

    public String updateApplicationCargoIssue(ApplicationCargoIssueRequest applicationRequest) {
        return applicationService.updateApplicationCargoIssue(applicationRequest);
    }

    @Transactional(readOnly = true)
    public List<ApplicationCargoIssueSyncResponse> getAllCargoIssues(Long syncDate) {
        return applicationService.getAllByCargoIssueAndSyncDate(syncDate);
    }

    public void editIncomeCargo(Long incomeCargoId, IncomeCargoDto incomeCargoDto) {
        var incomeCargo = incomeCargoRepository.findById(incomeCargoId)
                .orElseThrow(() -> new EntityNotFoundException("Груз с такой идентификатор не найден"));
        var result = incomeCargoMapper.applyIncomeCargo(incomeCargoDto, incomeCargo);
        cargoCalculations.cargoCalculations(result);

        incomeCargoRepository.save(result);
    }

    @Transactional(readOnly = true)
    public IncomeCargoDto getByIncomeCargoId(Long incomeCargoId) {
        return incomeCargoMapper.incomeCargoToIncomeCargoDto(incomeCargoRepository.getByIncomeCargoId(incomeCargoId));
    }
}
