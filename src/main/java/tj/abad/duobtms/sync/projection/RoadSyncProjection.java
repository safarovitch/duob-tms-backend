package tj.abad.duobtms.sync.projection;

import com.fasterxml.jackson.annotation.JsonFormat;
import org.springframework.beans.factory.annotation.Value;

import java.util.Date;

public interface RoadSyncProjection {
    Long getId();

    @Value("#{target?.truck.number ?: ''}")
    String getTruckNumber();

    @Value("#{target?.truck.trailer.number ?: ''}")
    String getTrailerNumber();

    @Value("#{target?.driver.name ?: ''}")
    String getDriverName();

    boolean isStatus();

    @JsonFormat(pattern = "dd.MM.yyyy")
    Date getDepartureDate();

    @JsonFormat(pattern = "dd.MM.yyyy")
    Date getArrivalDate();

    String getRoad();

    String getDescription();
}
