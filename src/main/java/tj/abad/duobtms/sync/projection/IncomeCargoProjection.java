package tj.abad.duobtms.sync.projection;

import org.springframework.beans.factory.annotation.Value;
import tj.abad.duobtms.database.model.*;

import java.time.LocalDateTime;

public interface IncomeCargoProjection {

    Long getId();

    String getSyncId();

    boolean isDeleted();

    LocalDateTime getCreatedDate();

    LocalDateTime getUpdatedDate();

    Long getSyncDate();

    double getWightCargo();

    double getLengthCargo();

    double getWidthCargo();

    double getHeightCargo();

    boolean isGroupCargo();

    int getQtyInGroup();

    String getTypeCalculation();

    double getPriceOne();

    double getTotalWeight();

    double getAmount();

    double getPriceOneVolume();

    double getTotalVolume();

    @Value("#{target.createdBy.id}")
    Long getCreatedBy();

    Long getProductId();

    Long getCustomCodeId();

    Long getWarehouseId();

    Long getClientId();

    Long getProviderId();

    Long getCargoTypeId();

    Long getTariffId();

}
