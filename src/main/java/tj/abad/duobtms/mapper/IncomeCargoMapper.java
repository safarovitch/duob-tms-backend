package tj.abad.duobtms.mapper;

import org.mapstruct.*;
import org.springframework.beans.factory.annotation.Autowired;
import tj.abad.duobtms.database.model.*;
import tj.abad.duobtms.database.model.application.ApplicationCargoIssue;
import tj.abad.duobtms.database.repository.*;
import tj.abad.duobtms.database.repository.application.ApplicationCargoIssueRepository;
import tj.abad.duobtms.dto.*;
import tj.abad.duobtms.sync.projection.IncomeCargoResponse;
import tj.abad.duobtms.utils.CargoUtils;
import tj.abad.duobtms.utils.RoadUtils;

import javax.persistence.EntityNotFoundException;
import java.util.Collection;
import java.util.List;

@Mapper(componentModel = "spring",
        uses = {
                EmployeeRepository.class,
                ProductRepository.class,
                CustomCodeRepository.class,
                WarehouseRepository.class,
                ClientRepository.class,
                ProviderRepository.class,
                CargoTypeRepository.class,
                TariffRepository.class
        },
        injectionStrategy = InjectionStrategy.CONSTRUCTOR)
public abstract class IncomeCargoMapper {
    @Autowired
    protected EmployeeRepository employeeRepository;
    @Autowired
    protected ProductRepository productRepository;
    @Autowired
    protected CustomCodeRepository customCodeRepository;
    @Autowired
    protected WarehouseRepository warehouseRepository;
    @Autowired
    protected ClientRepository clientRepository;
    @Autowired
    protected ProviderRepository providerRepository;
    @Autowired
    protected CargoTypeRepository cargoTypeRepository;
    @Autowired
    protected TariffRepository tariffRepository;
    @Autowired
    protected RoadRepository roadRepository;
    @Autowired
    protected ApplicationCargoIssueRepository applicationCargoIssueRepository;
    @Autowired
    protected CargoUtils cargoUtils;
    @Autowired
    protected RoadUtils roadUtils;
    @Autowired
    protected CargoStorageRepository cargoStorageRepository;

    @Mappings({
            @Mapping(target = "createdBy", expression = "java(employeeRepository.getOne(source.getCreatedBy()))"),
            @Mapping(target = "product", expression = "java(productRepository.getOne(source.getProductId()))"),
            @Mapping(target = "customCode", expression = "java(customCodeRepository.getOne(source.getCustomCodeId()))"),
            @Mapping(target = "warehouse", expression = "java(warehouseRepository.getOne(source.getWarehouseId()))"),
            @Mapping(target = "client", expression = "java(clientRepository.getOne(source.getClientId()))"),
            @Mapping(target = "provider", expression = "java(providerRepository.getOne(source.getProviderId()))"),
            @Mapping(target = "cargoType", expression = "java(cargoTypeRepository.getOne(source.getCargoTypeId()))"),
            @Mapping(target = "tariff", expression = "java(tariffRepository.getOne(source.getTariffId()))"),
            @Mapping(target = "cargos", expression = "java(toCargos(source.getCargoDtos()))"),
            @Mapping(target = "syncId", source = "id"),
            @Mapping(ignore = true, target = "id")
    })
    public abstract IncomeCargo toEntity(IncomeCargoDto source);

    @Mappings({
            @Mapping(target = "createdBy", source = "createdBy.id"),
            @Mapping(target = "productId", source = "product.id"),
            @Mapping(target = "customCodeId", source = "customCode.id"),
            @Mapping(target = "warehouseId", source = "warehouse.id"),
            @Mapping(target = "clientId", source = "client.id"),
            @Mapping(target = "providerId", source = "provider.id"),
            @Mapping(target = "cargoTypeId", source = "cargoType.id"),
            @Mapping(target = "tariffId", source = "tariff.id"),
            @Mapping(target = "cargoDtos", expression = "java(toCargoDtos(incomeCargo.getCargos()))")
    })
    public abstract IncomeCargoDto incomeCargoToIncomeCargoDto(IncomeCargo incomeCargo);

    @Mappings({
            @Mapping(target = "createdBy", expression = "java(employeeRepository.getOne(source.getCreatedBy()))"),
            @Mapping(target = "product", expression = "java(productRepository.getOne(source.getProductId()))"),
            @Mapping(target = "customCode", expression = "java(customCodeRepository.getOne(source.getCustomCodeId()))"),
            @Mapping(target = "warehouse", expression = "java(warehouseRepository.getOne(source.getWarehouseId()))"),
            @Mapping(target = "client", expression = "java(clientRepository.getOne(source.getClientId()))"),
            @Mapping(target = "provider", expression = "java(providerRepository.getOne(source.getProviderId()))"),
            @Mapping(target = "cargoType", expression = "java(cargoTypeRepository.getOne(source.getCargoTypeId()))"),
            @Mapping(target = "tariff", expression = "java(tariffRepository.getOne(source.getTariffId()))"),
            @Mapping(target = "cargos", ignore = true),
            @Mapping(target = "deleted", source = "deleted"),
            @Mapping(target = "syncId", source = "id"),
            @Mapping(ignore = true, target = "id"),
            @Mapping(ignore = true, target = "createdDate"),
            @Mapping(ignore = true, target = "updatedDate")
    })
    public abstract IncomeCargo applyIncomeCargo(IncomeCargoDto source, @MappingTarget IncomeCargo incomeCargo);

    @Mapping(target = "id", source = "syncId")
    public abstract IncomeCargoResponse toDto(IncomeCargo source);

    @Mappings({
            @Mapping(target = "productName", source = "product.name"),
            @Mapping(target = "cargoTypeName", source = "cargoType.name"),
            @Mapping(target = "clientCode", source = "client.code"),
            @Mapping(target = "providerCode", source = "provider.code"),
            @Mapping(target = "createdBy", source = "createdBy.name")
    })
    public abstract WarehouseStateResponse incomeCargoOfWarehouse(IncomeCargo incomeCargo);

    @Mappings({
            @Mapping(target = "createdBy", source = "createdBy.name"),
            @Mapping(target = "productName", source = "product.name"),
            @Mapping(target = "cargoTypeName", source = "cargoType.name"),
            @Mapping(target = "clientCode", source = "client.code"),
            @Mapping(target = "date", source = "updatedDate"),
            @Mapping(target = "cargos", ignore = true),
    })
    public abstract IncomeCargoHistoryDto toHistoryDto(IncomeCargo source);

    public abstract List<Cargo> toCargos(List<CargoDto> cargoDtos);

    public abstract List<CargoDto> toCargoDtos(List<Cargo> cargos);

    @Mappings({
            @Mapping(target = "storagePrice", expression = "java(roadUtils.round(cargoUtils.getStoragePrice(cargo), 3))"),
            @Mapping(target = "dueDays", expression = "java(cargoUtils.getDaysAfterExpiringFreeDays(cargo))")
    })
    public abstract CargoHistoryDto cargoToCargoHistoryDto(Cargo cargo);


    public abstract Collection<CargoHistoryDto> toHistoryCargoDtos(Collection<Cargo> cargos);

    @Mappings({
            @Mapping(ignore = true, target = "id"),
            @Mapping(target = "syncId", source = "id"),
            @Mapping(target = "warehouse", expression = "java(getWarehouse(cargoDto.getWarehouseId()))"),
            @Mapping(target = "road", expression = "java(getRoad(cargoDto.getRoadId()))"),
            @Mapping(target = "application", expression = "java(getApplicationCargoIssue(cargoDto.getApplicationId()))")

    })
    public abstract Cargo cargoDtoToCargo(CargoDto cargoDto);

    @Mappings({
            @Mapping(target = "id", source = "syncId"),
            @Mapping(target = "warehouseId", source = "warehouse.id"),
            @Mapping(target = "roadId", source = "road.id"),
            @Mapping(target = "applicationId", source = "application.syncId"),
            @Mapping(target = "storagePrice", expression = "java(roadUtils.round(cargoUtils.getStoragePrice(cargo), 3))"),
            @Mapping(target = "dueDays", expression = "java(cargoUtils.getDaysAfterExpiringFreeDays(cargo))")
    })
    public abstract CargoDto cargoToCargoDto(Cargo cargo);

    @Mappings({
            @Mapping(ignore = true, target = "id"),
            @Mapping(ignore = true, target = "archived"),
            @Mapping(target = "syncId", source = "id"),
            @Mapping(target = "warehouse", expression = "java(getWarehouse(cargoDto.getWarehouseId()))"),
            @Mapping(target = "road", expression = "java(getRoad(cargoDto.getRoadId()))"),
            @Mapping(target = "application", expression = "java(getApplicationCargoIssue(cargoDto.getApplicationId()))"),
            @Mapping(target = "cargoStorage", expression = "java(cargoStorage(cargoDto.getCargoStorageId()))")
    })
    public abstract Cargo applyCargo(CargoDto cargoDto, @MappingTarget Cargo cargo);

    protected Warehouse getWarehouse(Long warehouseId) {
        return (warehouseId != null) ? warehouseRepository.getById(warehouseId) : null;
    }

    protected Road getRoad(Long roadId) {
        return (roadId != null) ? roadRepository.getById(roadId) : null;
    }

    protected ApplicationCargoIssue getApplicationCargoIssue(String id) {
        return (id != null) ? applicationCargoIssueRepository.findBySyncId(id)
                .orElseThrow(() -> new EntityNotFoundException("Application with syncId=" + id + " does not exist")) : null;
    }

    protected String updatedBy(Employee employee) {
        return (employee != null) ? employee.getName() : null;
    }

    protected CargoStorage cargoStorage(Long id) {
        if (id == null) return null;
        return cargoStorageRepository.getById(id);
    }
}
