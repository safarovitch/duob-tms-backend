package tj.abad.duobtms.sync.projection;

import org.springframework.beans.factory.annotation.Value;
import tj.abad.duobtms.database.model.*;

import java.time.LocalDateTime;
import java.util.List;

public interface IncomeCargoProjection {
    @Value("#{target.syncId}")
    String getId();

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

    @Value("#{target.product.id}")
    Long getProductId();

    @Value("#{target.customCode.id}")
    Long getCustomCodeId();

    @Value("#{target.warehouse.id}")
    Long getWarehouseId();

    @Value("#{target.client.id}")
    Long getClientId();

    @Value("#{target.provider.id}")
    Long getProviderId();

    @Value("#{target.cargoType.id}")
    Long getCargoTypeId();

    @Value("#{target.tariff.id}")
    Long getTariffId();

    @Value("#{target.cargos}")
    List<CargoProjection> getCargoDtos();

}
