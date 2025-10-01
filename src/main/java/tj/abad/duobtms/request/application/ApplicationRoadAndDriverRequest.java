package tj.abad.duobtms.request.application;

import lombok.Builder;
import lombok.Data;
import tj.abad.duobtms.database.model.MoneyUnit;
import tj.abad.duobtms.database.model.application.ApplicationType;

import java.math.BigDecimal;

@Data
public class ApplicationRoadAndDriverRequest extends ApplicationRequest {
    private Long roadId;
    private ApplicationType type;
    private BigDecimal balanceTjs;
    private BigDecimal balanceUsd;

    @Builder(builderMethodName = "applicationRoadAndDriverRequestBuilder")
    public ApplicationRoadAndDriverRequest(Long id, MoneyUnit actualMoneyUnit, BigDecimal actualAmount, BigDecimal totalAmount, MoneyUnit convertMoneyUnit, BigDecimal currency,
                                           BigDecimal convertAmount, String description, Long roadId, ApplicationType type, BigDecimal balanceTjs, BigDecimal balanceUsd) {
        super(id, actualMoneyUnit, actualAmount, totalAmount, convertMoneyUnit, currency, convertAmount, description);
        this.roadId = roadId;
        this.type = type;
        this.balanceTjs = balanceTjs;
        this.balanceUsd = balanceUsd;
    }
}
