package tj.abad.duobtms.response;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Getter;
import lombok.Setter;
import tj.abad.duobtms.database.model.MoneyUnit;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
public class ExchangeTransactionResponse {
    private Long id;
    @JsonFormat(pattern = "dd.MM.yyyy HH:mm")
    private LocalDateTime createdDate;

    private MoneyUnit actualMoneyUnit;

    private BigDecimal actualAmount;

    private BigDecimal currency;

    private MoneyUnit convertMoneyUnit;

    private BigDecimal convertAmount;

    private String warehouseName;

    private String createdBy;

    private String description;
}
