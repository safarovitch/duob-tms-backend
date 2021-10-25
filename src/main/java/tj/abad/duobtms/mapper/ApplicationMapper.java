package tj.abad.duobtms.mapper;

import org.mapstruct.*;
import org.springframework.beans.factory.annotation.Autowired;
import tj.abad.duobtms.database.model.application.*;
import tj.abad.duobtms.database.repository.ArticleRepository;
import tj.abad.duobtms.database.repository.ClientRepository;
import tj.abad.duobtms.database.repository.EmployeeRepository;
import tj.abad.duobtms.database.repository.WarehouseRepository;
import tj.abad.duobtms.dto.EmployeeOptionDto;
import tj.abad.duobtms.request.application.*;
import tj.abad.duobtms.response.ApplicationArticleInResponse;
import tj.abad.duobtms.response.ApplicationArticleOutResponse;
import tj.abad.duobtms.response.ApplicationClientBalanceResponse;
import tj.abad.duobtms.response.ApplicationMoneyTransferResponse;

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

//   @Mappings({
//            @Mapping(target = "syncId", source="id"),
//            @Mapping(target = "in_warehouse", ignore = true),
//            @Mapping(target = "toWarehouse", ignore = true),
//            @Mapping(target = "moneyTransaction", ignore = true),
//            @Mapping(target = "moneyOnRoad", ignore = true),
//            @Mapping(target = "createdBy", expression = "java(employeeRepository.getById(applicationRequest.getCreatedById()))"),
//            @Mapping(target = "client", expression = "java(clientRepository.getById(applicationRequest.getClientId()))"),
//            @Mapping(target = "article", ignore = true),
//            @Mapping(target = "applicationType", expression = "java(tj.abad.duobtms.database.model.application.ApplicationType.OUTCOME_TRANSFER_WAREHOUSE)"),
//            @Mapping(target = "moneyUnit", expression="java(tj.abad.duobtms.database.model.MoneyUnit.USD)"),
//            @Mapping(target = "employee", ignore = true),
//            @Mapping(target = "currency", expression="java(java.math.BigDecimal.ONE)"),
//            @Mapping(target = "totalUSD", expression="java(applicationRequest.getAmount())"),
//    })
//    public abstract Application toEntity(ApplicationCargoIssueRequest applicationRequest);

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
}
