package tj.abad.duobtms.mapper;

import org.mapstruct.*;
import org.springframework.beans.factory.annotation.Autowired;
import tj.abad.duobtms.database.model.application.*;
import tj.abad.duobtms.database.repository.ArticleRepository;
import tj.abad.duobtms.database.repository.ClientRepository;
import tj.abad.duobtms.database.repository.EmployeeRepository;
import tj.abad.duobtms.database.repository.WarehouseRepository;
import tj.abad.duobtms.dto.CargoDetailsDto;
import tj.abad.duobtms.dto.ClientOptionDto;
import tj.abad.duobtms.dto.EmployeeOptionDto;
import tj.abad.duobtms.request.application.*;
import tj.abad.duobtms.response.ApplicationArticleInResponse;
import tj.abad.duobtms.response.ApplicationArticleOutResponse;
import tj.abad.duobtms.response.ApplicationClientBalanceResponse;
import tj.abad.duobtms.response.ApplicationMoneyTransferResponse;
import tj.abad.duobtms.response.application.ApplicationCargoIssueResponse;
import tj.abad.duobtms.response.application.ApplicationCargoIssueSyncResponse;

import java.util.List;
import java.util.stream.Collectors;

@Mapper
public abstract class ApplicationMapper {

    @Autowired
    protected ClientRepository clientRepository;
    @Autowired
    protected EmployeeRepository employeeRepository;
    @Autowired
    protected ArticleRepository articleRepository;
    @Autowired
    protected WarehouseRepository warehouseRepository;

    @Mappings({
            @Mapping(target = "createdBy", ignore = true),
            @Mapping(target = "inWarehouse", ignore = true),
            @Mapping(target = "client", ignore = true),
            @Mapping(target = "status", ignore = true),
            @Mapping(target = "convertMoneyUnit", ignore = true),
            @Mapping(target = "currency", ignore = true),
            @Mapping(target = "convertAmount", ignore = true),
            @Mapping(target = "type", source = "actionType"),
    })
    public abstract ApplicationClientBalance toEntity(ApplicationClientBalanceRequest applicationRequest);

    @Mappings({
            @Mapping(target = "createdBy", ignore = true),
            @Mapping(target = "inWarehouse", ignore = true),
            @Mapping(target = "article", ignore = true),
            @Mapping(target = "employee", ignore = true),
            @Mapping(target = "status", ignore = true),
            @Mapping(target = "convertMoneyUnit", ignore = true),
            @Mapping(target = "currency", ignore = true),
            @Mapping(target = "convertAmount", ignore = true),
            @Mapping(target = "type", ignore = true),
    })
    public abstract ApplicationArticle toEntity(ApplicationArticleInRequest applicationRequest);

    @Mappings({
            @Mapping(target = "createdBy", ignore = true),
            @Mapping(target = "inWarehouse", ignore = true),
            @Mapping(target = "article", ignore = true),
            @Mapping(target = "employee", ignore = true),
            @Mapping(target = "status", ignore = true),
            @Mapping(target = "convertMoneyUnit", ignore = true),
            @Mapping(target = "currency", ignore = true),
            @Mapping(target = "convertAmount", ignore = true),
            @Mapping(target = "type", ignore = true),
    })
    public abstract ApplicationArticle toEntity(ApplicationArticleOutRequest applicationRequest);

    @Mappings({
            @Mapping(target = "createdBy", ignore = true),
            @Mapping(target = "inWarehouse", ignore = true),
            @Mapping(target = "transferBy", ignore = true),
            @Mapping(target = "toWarehouse", ignore = true),
            @Mapping(target = "amountOnRoad", ignore = true),
            @Mapping(target = "onRoadMoneyUnit", ignore = true),
            @Mapping(target = "delivered", ignore = true),
            @Mapping(target = "status", ignore = true),
            @Mapping(target = "convertMoneyUnit", ignore = true),
            @Mapping(target = "currency", ignore = true),
            @Mapping(target = "convertAmount", ignore = true),
    })
    public abstract ApplicationMoneyTransfer toEntity(ApplicationMoneyTransferRequest applicationRequest);

    @Mappings({
            @Mapping(target = "id", ignore = true),
            @Mapping(target = "createdBy", ignore = true),
            @Mapping(target = "client", ignore = true),
            @Mapping(target = "convert", ignore = true),
            @Mapping(target = "convertMoneyUnit", ignore = true),
            @Mapping(target = "currency", ignore = true),
            @Mapping(target = "convertAmount", ignore = true),
            @Mapping(target = "syncDate", ignore = true),
            @Mapping(target = "inWarehouse", ignore = true),
            @Mapping(target = "syncId", source = "id"),
            @Mapping(target = "actualAmount", source = "amount"),
    })
    public abstract ApplicationCargoIssue toEntity(ApplicationCargoIssueRequest applicationRequest);

    @Mappings({
            @Mapping(target = "id", ignore = true),
            @Mapping(target = "createdBy", ignore = true),
            @Mapping(target = "client", ignore = true),
            @Mapping(target = "convert", ignore = true),
            @Mapping(target = "convertMoneyUnit", ignore = true),
            @Mapping(target = "currency", ignore = true),
            @Mapping(target = "convertAmount", ignore = true),
            @Mapping(target = "syncDate", ignore = true),
            @Mapping(target = "inWarehouse", ignore = true),
            @Mapping(target = "actualAmount", ignore = true),
            @Mapping(target = "syncId", source = "id"),
    })
    public abstract ApplicationCargoIssue apply(ApplicationCargoIssueRequest applicationRequest,
                                                @MappingTarget ApplicationCargoIssue application);

    @Mappings({
            @Mapping(target = "createdBy", ignore = true),
            @Mapping(target = "inWarehouse", ignore = true),
            @Mapping(target = "client", ignore = true),
            @Mapping(target = "status", ignore = true),
            @Mapping(target = "convertMoneyUnit", ignore = true),
            @Mapping(target = "currency", ignore = true),
            @Mapping(target = "convertAmount", ignore = true),
            @Mapping(target = "type", source = "actionType"),
    })
    public abstract ApplicationClientBalance apply(ApplicationClientBalanceRequest applicationRequest,
                                                   @MappingTarget ApplicationClientBalance application);

    @Mappings({
            @Mapping(target = "createdBy", ignore = true),
            @Mapping(target = "inWarehouse", ignore = true),
            @Mapping(target = "article", ignore = true),
            @Mapping(target = "employee", ignore = true),
            @Mapping(target = "status", ignore = true),
            @Mapping(target = "convertMoneyUnit", ignore = true),
            @Mapping(target = "currency", ignore = true),
            @Mapping(target = "convertAmount", ignore = true),
            @Mapping(target = "type", ignore = true),
    })
    public abstract ApplicationArticle apply(ApplicationArticleInRequest applicationRequest,
                                             @MappingTarget ApplicationArticle application);

    @Mappings({
            @Mapping(target = "actionType", source = "type"),
            @Mapping(target = "cashierName", expression = "java(cashierName(application))")
    })
    public abstract ApplicationClientBalanceResponse toBalanceClientResponse(ApplicationClientBalance application);

    @Mappings({
            @Mapping(target = "article", source = "article"),
            @Mapping(target = "cashierName", expression = "java(cashierName(application))")
    })
    public abstract ApplicationArticleInResponse toArticleInResponse(ApplicationArticle application);

    @Mappings({
            @Mapping(target = "article", source = "article"),
            @Mapping(target = "employee", source = "employee"),
            @Mapping(target = "cashierName", expression = "java(cashierName(application))")
    })
    public abstract ApplicationArticleOutResponse toArticleOutResponse(ApplicationArticle application);

    @Mappings({
            @Mapping(target = "createdBy", source = "createdBy"),
            @Mapping(target = "fromCashier", source = "transferBy"),
            @Mapping(target = "toCashier", expression = "java(toCashier(application))"),
            @Mapping(target = "fromWarehouse", source = "inWarehouse"),
            @Mapping(target = "toWarehouse", source = "toWarehouse"),
    })
    public abstract ApplicationMoneyTransferResponse toMoneyTransferResponse(ApplicationMoneyTransfer application);

    @Mappings({
            @Mapping(target = "createdBy", source = "createdBy"),
            @Mapping(target = "client", expression = "java(client(application))"),
            @Mapping(target = "approvalBy", expression = "java(approvalBy(application))"),
            @Mapping(target = "cargos", ignore = true),
    })
    public abstract ApplicationCargoIssueResponse toCargoIssueResponse(ApplicationCargoIssue application);

    @Mappings({
            @Mapping(target = "id", source = "syncId"),
            @Mapping(target = "syncDate", source = "syncDate"),
            @Mapping(target = "amount", source = "actualAmount"),
            @Mapping(target = "createdById", source = "createdBy.id"),
            @Mapping(target = "clientId", source = "client.id"),
    })
    public abstract ApplicationCargoIssueSyncResponse toCargoIssueSyncResponse(ApplicationCargoIssue application);


    @Mappings({
            @Mapping(target = "createdBy", source = "createdBy"),
            @Mapping(target = "client", expression = "java(client(application))"),
            @Mapping(target = "approvalBy", expression = "java(approvalBy(application))"),
            @Mapping(target = "cargos", expression = "java(cargos(application))"),
    })
    public abstract ApplicationCargoIssueResponse toCargoDetailsIssueResponse(ApplicationCargoIssue application);

    @ValueMappings({
            @ValueMapping(target = "REFILL", source = "INCOME"),
            @ValueMapping(target = "RETURN", source = "OUTCOME")
    })
    public abstract ActionType toActionType(ApplicationType type);

    @ValueMappings({
            @ValueMapping(target = "INCOME", source = "REFILL"),
            @ValueMapping(target = "OUTCOME", source = "RETURN")
    })
    public abstract ApplicationType toApplicationType(ActionType actionType);

    public String cashierName(Application source) {
        return source.getMoneyTransactions().isEmpty() ? null : source.getMoneyTransactions().get(0).getCreatedBy().getName();
    }

    public EmployeeOptionDto toCashier(ApplicationMoneyTransfer source) {
        if (source.isDelivered()) {
            var employee = source.getMoneyTransactions().get(1).getCreatedBy();
            return EmployeeOptionDto.builder().id(employee.getId()).name(employee.getName()).build();
        }
        return null;
    }

    protected EmployeeOptionDto approvalBy(ApplicationCargoIssue application) {
        if (application.getMoneyTransactions().isEmpty()) {
            return null;
        }
        var approvalBy = application.getMoneyTransactions().get(0).getCreatedBy();
        return EmployeeOptionDto.builder().id(approvalBy.getId()).name(approvalBy.getName()).build();
    }

    protected ClientOptionDto client(ApplicationCargoIssue application) {
        var client = application.getClient();
        if (client != null) {
            return ClientOptionDto.clientOptionDtoBuilder()
                    .id(client.getId())
                    .name(client.getName())
                    .balance(client.getBalance())
                    .code(client.getCode())
                    .build();
        }
        return null;
    }

    protected List<CargoDetailsDto> cargos(ApplicationCargoIssue application) {
        return application.getCargos().stream().map(e ->
                CargoDetailsDto.cargoDetailsDtoBuilder()
                        .barcode(e.getBarcode())
                        .groupCargo(e.getIncomeCargo().isGroupCargo())
                        .product(e.getIncomeCargo().getProduct().getName())
                        .type(e.getIncomeCargo().getCargoType().getName())
                        .lengthCargo(e.getIncomeCargo().getLengthCargo())
                        .widthCargo(e.getIncomeCargo().getWidthCargo())
                        .heightCargo(e.getIncomeCargo().getHeightCargo())
                        .wightCargo(e.getIncomeCargo().getWightCargo())
                        .totalVolume(e.getIncomeCargo().getTotalVolume())
                        .createdDate(e.getIncomeCargo().getCreatedDate())
                        .build()
        ).collect(Collectors.toList());
    }
}
