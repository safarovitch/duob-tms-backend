package tj.abad.duobtms.sync.projection;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.springframework.beans.factory.annotation.Value;
import tj.abad.duobtms.database.model.RoadStatus;

import java.util.Date;

public interface RoadSyncProjection extends CommonProjection {


    @Value("#{target.privateTruck ? target.privateTruckNumber : target.truckNumber}")
    String getTruckNumber();


    @Value("#{target.privateTruck ? target.containerNumber : target.trailerNumber}")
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

    boolean isArchived();
}
