package tj.abad.duobtms.database.projection;

import org.springframework.beans.factory.annotation.Value;

public interface TruckProjection {
    Long getId();

    String getNumber();

    @Value("#{target.trailer?.number ?: null}")
    String getTrailerNumber();

    @Value("#{target.driver?.name ?: null}")
    String getDriverName();

    double getResidueOfTank();

    Double getWeight();
}

