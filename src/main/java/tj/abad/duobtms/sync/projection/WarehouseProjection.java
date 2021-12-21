package tj.abad.duobtms.sync.projection;

import com.fasterxml.jackson.annotation.JsonProperty;

public interface WarehouseProjection extends CommonProjection {
    String getName();

    @JsonProperty("fuelBalance")
    double getFuel_Balance();

    boolean isDestination();
}
