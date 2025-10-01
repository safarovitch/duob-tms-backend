package tj.abad.duobtms.request;

import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
public class ApplicationTransactionRequest {
    private BigDecimal actualAmount;
    private BigDecimal currency;
    private BigDecimal convertAmount;
    private BigDecimal totalAmount;

    @Builder(builderMethodName = "applicationTransactionRequestBuilder")
    public ApplicationTransactionRequest(BigDecimal actualAmount, BigDecimal currency, BigDecimal convertAmount, BigDecimal totalAmount) {
        this.actualAmount = actualAmount;
        this.currency = currency;
        this.convertAmount = convertAmount;
        this.totalAmount = totalAmount;
    }
}
