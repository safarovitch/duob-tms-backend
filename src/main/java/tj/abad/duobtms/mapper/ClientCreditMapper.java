package tj.abad.duobtms.mapper;

import org.mapstruct.InjectionStrategy;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;
import org.springframework.beans.factory.annotation.Autowired;
import tj.abad.duobtms.database.model.ClientCredit;
import tj.abad.duobtms.database.repository.ClientRepository;
import tj.abad.duobtms.database.repository.WarehouseRepository;
import tj.abad.duobtms.request.ClientCreditRequest;

@Mapper(componentModel = "spring",
        uses = {
                ClientRepository.class,
                WarehouseRepository.class
        },
        injectionStrategy = InjectionStrategy.CONSTRUCTOR)
public abstract class ClientCreditMapper {
    @Autowired
    protected ClientRepository clientRepository;
    @Autowired
    protected WarehouseRepository warehouseRepository;

    @Mappings({
            @Mapping(target = "client", expression = "java(clientRepository.findById(source.getClientId()).orElseThrow(() " +
                    "-> new javax.persistence.EntityNotFoundException(\"Клиент \" + source.getClientId() + \" не найден\")))"),
            @Mapping(target = "warehouse", expression = "java(warehouseRepository.findById(source.getWarehouseId()).orElseThrow(() " +
                    "-> new javax.persistence.EntityNotFoundException(\"Склад \" + source.getWarehouseId() + \" не найден\")))"),
            @Mapping(target = "createdBy", expression = "java(tj.abad.duobtms.utils.SessionUtils.currentEmployee())"),
            @Mapping(ignore = true, target = "balance"),
            @Mapping(ignore = true, target = "adminApproval"),
            @Mapping(ignore = true, target = "cashierApproval")
    })
    public abstract ClientCredit toEntity(ClientCreditRequest source);
}
