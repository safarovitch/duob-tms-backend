package tj.abad.duobtms.sync.projection;

import java.time.LocalDateTime;

public interface CargoStorageProjection {
    Long getId();

    LocalDateTime getCreatedDate();

    int getFreeTime();

    double getPrice();
}
