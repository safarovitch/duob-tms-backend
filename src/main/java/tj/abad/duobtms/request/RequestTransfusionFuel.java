package tj.abad.duobtms.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RequestTransfusionFuel {
    private Long fromTruckId;
    private Long toTruckId;
    private double volume;
    private String description;
}
