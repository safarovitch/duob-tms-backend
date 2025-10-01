package tj.abad.duobtms.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RequestTransfusionFuel {
    private Long fromTruckId;
    private Long toTruckId;
    private BigDecimal volume;
    private String description;
}
