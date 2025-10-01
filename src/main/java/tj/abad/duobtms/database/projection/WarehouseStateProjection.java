package tj.abad.duobtms.database.projection;

import org.springframework.beans.factory.annotation.Value;

public interface WarehouseStateProjection {

    @Value("#{target.weight != null ? @roadUtils.round(target.weight, 3) : 0.0}")
    double getWeight();

    @Value("#{target.volume != null ? @roadUtils.round(target.volume, 3) : 0.0}")
    double getVolume();

    @Value("#{target.price != null ? @roadUtils.round(target.price, 3) : 0.0}")
    double getPrice();

    @Value("#{target.place != null ? @roadUtils.round(target.place, 3) : 0.0}")
    double getPlace();

}
