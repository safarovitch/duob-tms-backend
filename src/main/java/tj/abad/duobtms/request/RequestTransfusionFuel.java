package tj.abad.duobtms.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RequestTransfusionFuel {
    private Long fromTruck;
    private Long toTruck;
    private double volume;
    private String description;
}
