package tj.abad.duobtms.response;

import org.springframework.beans.factory.annotation.Value;

public interface RoadCargoProjection {
    @Value("#{target.syncId}")
    String getId();

    String getBarcode();

    @Value("#{target.road != null ? target.road.id : null}")
    Long getRoadId();

    String getDescription();

}
