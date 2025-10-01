package tj.abad.duobtms.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class FuelBalanceResponse {
    private double fuelTrucks;
    private double fuelBalanceWarehouse;
    private double fuelTotal;
}
