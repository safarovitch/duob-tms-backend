package tj.abad.duobtms.mapper;

import org.mapstruct.*;
import org.springframework.beans.factory.annotation.Autowired;
import tj.abad.duobtms.database.model.ApplicationClientBalance;
import tj.abad.duobtms.database.model.ApplicationType;
import tj.abad.duobtms.database.repository.ArticleRepository;
import tj.abad.duobtms.database.repository.ClientRepository;
import tj.abad.duobtms.database.repository.EmployeeRepository;
import tj.abad.duobtms.database.repository.WarehouseRepository;
import tj.abad.duobtms.request.ActionType;
import tj.abad.duobtms.request.ApplicationClientBalanceRequest;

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
            @Mapping(target = "type", source = "actionType"),
    })
    public abstract ApplicationClientBalance toEntity(ApplicationClientBalanceRequest applicationRequest);

    /*@Mappings({
            @Mapping(target = "createdBy", expression = "java(tj.abad.duobtms.utils.SessionUtils.currentEmployee())"),
            @Mapping(target = "article", expression = "java(articleRepository.getById(applicationRequest.getArticleId()))"),
            @Mapping(target = "applicationType", expression = "java(tj.abad.duobtms.database.model.ApplicationType.INCOME_BY_ARTICLE)"),
            @Mapping(target = "employee", ignore = true),
            @Mapping(target = "client", ignore = true),
            @Mapping(target = "currency", ignore = true),
            @Mapping(target = "totalUSD", ignore = true),
    })
    public abstract Application toEntity(IncomeApplicationArticleRequest applicationRequest);

    @Mappings({
            @Mapping(target = "employee", expression = "java(employeeRepository.getById(applicationRequest.getEmployeeId()))"),
            @Mapping(target = "createdBy", expression = "java(tj.abad.duobtms.utils.SessionUtils.currentEmployee())"),
            @Mapping(target = "article", expression = "java(articleRepository.getById(applicationRequest.getArticleId()))"),
            @Mapping(target = "applicationType", expression = "java(tj.abad.duobtms.database.model.ApplicationType.OUTCOME_BY_ARTICLE)"),
            @Mapping(target = "client", ignore = true),
            @Mapping(target = "moneyTransaction", ignore = true),
            @Mapping(target = "currency", ignore = true),
            @Mapping(target = "totalUSD", ignore = true),
    })
    public abstract Application toEntity(OutcomeApplicationRequest applicationRequest);

    @Mappings({
            @Mapping(target = "toWarehouse", expression = "java(warehouseRepository.getById(applicationRequest.getToWarehouseId()))"),
            @Mapping(target = "createdBy", expression = "java(tj.abad.duobtms.utils.SessionUtils.currentEmployee())"),
            @Mapping(target = "applicationType", expression = "java(tj.abad.duobtms.database.model.ApplicationType.OUTCOME_TRANSFER_WAREHOUSE)"),
            @Mapping(target = "client", ignore = true),
            @Mapping(target = "moneyTransaction", ignore = true),
            @Mapping(target = "employee", ignore = true),
            @Mapping(target = "article", ignore = true),
            @Mapping(target = "currency", ignore = true),
            @Mapping(target = "totalUSD", ignore = true),
    })
    public abstract Application toEntity(OutcomeApplicationTransferWarehouseRequest applicationRequest);

    @Mappings({
            @Mapping(target = "syncId", source="id"),
            @Mapping(target = "in_warehouse", ignore = true),
            @Mapping(target = "toWarehouse", ignore = true),
            @Mapping(target = "moneyTransaction", ignore = true),
            @Mapping(target = "moneyOnRoad", ignore = true),
            @Mapping(target = "createdBy", expression = "java(employeeRepository.getById(applicationRequest.getCreatedById()))"),
            @Mapping(target = "client", expression = "java(clientRepository.getById(applicationRequest.getClientId()))"),
            @Mapping(target = "article", ignore = true),
            @Mapping(target = "applicationType", expression = "java(tj.abad.duobtms.database.model.ApplicationType.OUTCOME_TRANSFER_WAREHOUSE)"),
            @Mapping(target = "moneyUnit", expression="java(tj.abad.duobtms.database.model.MoneyUnit.USD)"),
            @Mapping(target = "employee", ignore = true),
            @Mapping(target = "currency", expression="java(java.math.BigDecimal.ONE)"),
            @Mapping(target = "totalUSD", expression="java(applicationRequest.getAmount())"),
    })
    public abstract Application toEntity(ApplicationCargoIssueRequest applicationRequest);

    @Mappings({
            @Mapping(target = "createdBy", expression = "java(tj.abad.duobtms.utils.SessionUtils.currentEmployee())"),
            @Mapping(target = "client", expression = "java(clientRepository.getById(applicationRequest.getClientId()))"),
            @Mapping(target = "applicationType", source = "actionType"),
            @Mapping(target = "article", ignore = true),
            @Mapping(target = "employee", ignore = true)
    })
    public abstract Application apply(ApplicationClientBalanceRequest applicationRequest,
                                      @MappingTarget Application application);

    @Mappings({
            @Mapping(target = "createdBy", expression = "java(tj.abad.duobtms.utils.SessionUtils.currentEmployee())"),
            @Mapping(target = "article", expression = "java(articleRepository.getById(applicationRequest.getArticleId()))"),
            @Mapping(target = "client", ignore = true),
            @Mapping(target = "employee", ignore = true),
            @Mapping(target = "currency", ignore = true),
            @Mapping(target = "totalUSD", ignore = true),
    })
    public abstract Application apply(IncomeApplicationArticleRequest applicationRequest,
                                      @MappingTarget Application application);

    @Mappings({
            @Mapping(target = "client.id", source = "client.id"),
            @Mapping(target = "client.name", source = "client.name"),
            @Mapping(target = "createdBy.id", source = "createdBy.id"),
            @Mapping(target = "createdBy.name", source = "createdBy.name"),
            @Mapping(target = "actionType", source = "applicationType"),
            @Mapping(target = "cashierName", expression = "java(getCashierName(application))")

    })
    public abstract IncomeApplicationBalanceClientResponse toResponseBalanceClient(Application application);

    @Mappings({
            @Mapping(target = "createdBy.id", source = "createdBy.id"),
            @Mapping(target = "createdBy.name", source = "createdBy.name"),
            @Mapping(target = "article.id", source = "article.id"),
            @Mapping(target = "article.name", source = "article.name"),
            @Mapping(target = "cashierName", expression = "java(getCashierName(application))")
    })
    public abstract IncomeApplicationArticleResponse toResponseArticle(Application application);

    @Mappings({
            @Mapping(target = "employee.id", source = "employee.id"),
            @Mapping(target = "employee.name", source = "employee.name"),
            @Mapping(target = "createdBy.id", source = "createdBy.id"),
            @Mapping(target = "createdBy.name", source = "createdBy.name"),
            @Mapping(target = "articleName", source = "article.name"),
            @Mapping(target = "cashierName", expression = "java(getCashierName(application))")
    })
    public abstract OutcomeApplicationResponse toResponseOutcome(Application application);

    @Mappings({
            @Mapping(target = "toWarehouse.id", source = "toWarehouse.id"),
            @Mapping(target = "toWarehouse.name", source = "toWarehouse.name"),
            @Mapping(target = "createdBy.id", source = "createdBy.id"),
            @Mapping(target = "createdBy.name", source = "createdBy.name"),
            @Mapping(target = "toCashierName", expression = "java(getCashierName(application))"),
            @Mapping(target = "fromCashier", expression = "java(getCashierNameFromMoneyOnRoad(application))")
    })
    public abstract OutcomeApplicationTransferWarehouseResponse toResponseOutcomeTransferWarehouse(Application application);


    @ValueMappings({
            @ValueMapping(source = "REFILL", target = "INCOME_FILL_CLIENT_BALANCE"),
            @ValueMapping(source = "RETURN", target = "OUTCOME_RETURN_CLIENT_BALANCE")
    })
    public abstract ApplicationType actionTypeToApplicationType(ActionType actionType);
*/
    @ValueMappings({
            @ValueMapping(target = "REFILL", source = "INCOME"),
            @ValueMapping(target = "RETURN", source = "OUTCOME")
    })
    public abstract ActionType toActionType(ApplicationType applicationType);

    @ValueMappings({
            @ValueMapping(target = "INCOME", source = "REFILL"),
            @ValueMapping(target = "OUTCOME", source = "RETURN")
    })
    public abstract ApplicationType toApplicationType(ActionType actionType);
  /*
    public String getCashierName(Application source) {
        return source.getMoneyTransaction() != null ? source.getMoneyTransaction().getCreatedBy().getName() : null;
    }

    public EmployeeOptionDto getCashierNameFromMoneyOnRoad(Application source) {
        var moneyOnRoad = source.getMoneyOnRoad();
        if (moneyOnRoad != null) {
            return EmployeeOptionDto.builder()
                    .id(moneyOnRoad.getCreatedBy().getId())
                    .name(moneyOnRoad.getCreatedBy().getName())
                    .build();
        }
        return null;
    }
*/
}
