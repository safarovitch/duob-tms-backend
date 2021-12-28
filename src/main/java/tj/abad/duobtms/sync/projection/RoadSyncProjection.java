package tj.abad.duobtms.sync.projection;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.springframework.beans.factory.annotation.Value;
import tj.abad.duobtms.database.model.RoadStatus;

import java.util.Date;

public interface RoadSyncProjection extends CommonProjection {

    String getTruckNumber();

    String getTrailerNumber();

    RoadStatus getStatus();

    @JsonFormat(pattern = "dd.MM.yyyy")
    @JsonProperty(value = "departureDate")
    Date getdeparture_date();

    @JsonFormat(pattern = "dd.MM.yyyy")
    @JsonProperty(value = "arrivalDate")
    Date getarrival_date();

    String getRoad();

    String getDescription();
}
