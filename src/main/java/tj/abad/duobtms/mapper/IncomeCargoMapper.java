package tj.abad.duobtms.mapper;

import org.mapstruct.InjectionStrategy;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;
import org.springframework.beans.factory.annotation.Autowired;
import tj.abad.duobtms.database.model.Cargo;
import tj.abad.duobtms.database.model.IncomeCargo;
import tj.abad.duobtms.database.repository.*;
import tj.abad.duobtms.dto.CargoDto;
import tj.abad.duobtms.dto.IncomeCargoDto;
import tj.abad.duobtms.sync.projection.IncomeCargoResponse;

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

    @Mappings({
            @Mapping(target = "createdBy", expression = "java(employeeRepository.findById(source.getCreatedBy()).orElseThrow(() " +
                    "-> new tj.abad.duobtms.exception.EntityNotFoundException(\"Entity with \" + source.getCreatedBy() + \"not found\")))"),
            @Mapping(target = "product", expression = "java(productRepository.findById(source.getProductId()).orElseThrow(() " +
                    "-> new tj.abad.duobtms.exception.EntityNotFoundException(\"Entity with \" + source.getProductId() + \"not found\")))"),
            @Mapping(target = "customCode", expression = "java(customCodeRepository.findById(source.getCustomCodeId()).orElseThrow(() " +
                    "-> new tj.abad.duobtms.exception.EntityNotFoundException(\"Entity with \" + source.getCustomCodeId() + \"not found\")))"),
            @Mapping(target = "warehouse", expression = "java(warehouseRepository.findById(source.getWarehouseId()).orElseThrow(() " +
                    "-> new tj.abad.duobtms.exception.EntityNotFoundException(\"Entity with \" + source.getWarehouseId() + \"not found\")))"),
            @Mapping(target = "client", expression = "java(clientRepository.findById(source.getClientId()).orElseThrow(() " +
                    "-> new tj.abad.duobtms.exception.EntityNotFoundException(\"Entity with \" + source.getClientId() + \"not found\")))"),
            @Mapping(target = "provider", expression = "java(providerRepository.findById(source.getProviderId()).orElseThrow(() " +
                    "-> new tj.abad.duobtms.exception.EntityNotFoundException(\"Entity with \" + source.getProviderId() + \"not found\")))"),
            @Mapping(target = "cargoType", expression = "java(cargoTypeRepository.findById(source.getCargoTypeId()).orElseThrow(() " +
                    "-> new tj.abad.duobtms.exception.EntityNotFoundException(\"Entity with \" + source.getCargoTypeId() + \"not found\")))"),
            @Mapping(target = "tariff", expression = "java(tariffRepository.findById(source.getTariffId()).orElseThrow(() " +
                    "-> new tj.abad.duobtms.exception.EntityNotFoundException(\"Entity with \" + source.getTariffId() + \"not found\")))"),
            @Mapping(target = "cargos", expression = "java(toCargos(source.getCargoDtos()))"),
            @Mapping(target = "syncId", source = "id"),
            @Mapping(ignore = true, target = "id")
    })
    public abstract IncomeCargo toEntity(IncomeCargoDto source);

    @Mapping(target = "id", source = "syncId")
    public abstract IncomeCargoResponse toDto(IncomeCargo source);

    public abstract List<Cargo> toCargos(List<CargoDto> cargoDtos);

    public abstract List<CargoDto> toCargoDtos(List<Cargo> cargos);

    @Mapping(ignore = true, target = "id")
    @Mapping(target = "syncId", source = "id")
    public abstract Cargo cargoDtoToCargo(CargoDto cargoDto);

    @Mapping(target = "id", source = "syncId")
    public abstract CargoDto cargoToCargoDto(Cargo cargo);
}
