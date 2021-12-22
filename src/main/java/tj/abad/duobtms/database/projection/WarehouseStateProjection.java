package tj.abad.duobtms.database.projection;

import org.springframework.beans.factory.annotation.Value;

public interface WarehouseStateProjection {

    @Value("#{target.volume != null ? target.volume : 0.0}")
    double getVolume();

    @Value("#{target.price != null ? target.price : 0.0}")
    double getPrice();

    @Value("#{target.place != null ? target.place : 0.0}")
    double getPlace();
}
