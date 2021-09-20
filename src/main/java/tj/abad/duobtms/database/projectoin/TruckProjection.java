package tj.abad.duobtms.database.projectoin;

import org.springframework.beans.factory.annotation.Value;

public interface TruckProjection {
    Long getId();

    @Value("#{target.type.name}")
    String getType();

    String getNumber();
    @Value("#{target.trailer.number}")
    String getTrailerNumber();

    double getResidueOfTank();
}
