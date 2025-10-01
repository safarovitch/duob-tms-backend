package tj.abad.duobtms.response;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Builder
public class TotalCargoResponse {
    private BigDecimal totalVolume;
    private BigDecimal totalWeight;
    private BigDecimal amount;
    private Long totalPlace;
}
