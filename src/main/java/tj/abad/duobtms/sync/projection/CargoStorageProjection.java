package tj.abad.duobtms.sync.projection;

import com.fasterxml.jackson.annotation.JsonProperty;

public interface CargoStorageProjection {
    Long getId();

    @JsonProperty(value = "freeTime")
    int getfree_time();

    double getPrice();
}
