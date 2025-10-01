package tj.abad.duobtms.sync.projection;

import com.fasterxml.jackson.annotation.JsonProperty;

public interface WarehouseProjection extends CommonProjection {
    String getName();

    @JsonProperty("fuelBalance")
    double getfuel_balance();

    boolean isDestination();
}
