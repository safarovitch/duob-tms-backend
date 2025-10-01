package tj.abad.duobtms.sync.projection;

import org.springframework.beans.factory.annotation.Value;

import java.time.LocalDateTime;
import java.util.List;

public interface IncomeCargoProjection {
    @Value("#{target.syncId}")
    String getId();

    boolean isDeleted();

    LocalDateTime getCreatedDate();

    LocalDateTime getUpdatedDate();

    Long getSyncDate();

    double getWeightCargo();

    double getLengthCargo();

    double getWidthCargo();

    double getHeightCargo();

    boolean isGroupCargo();

    int getQtyInGroup();

    String getTypeCalculation();

    double getPriceOne();

    double getTotalWeight();

    double getDiscount();

    double getAmount();

    double getPriceOneVolume();

    double getTotalVolume();

    @Value("#{target.createdBy !=null ? target.createdBy.id : null}")
    Long getCreatedBy();

    @Value("#{target.product !=null ? target.product.id : null}")
    Long getProductId();

    @Value("#{target.customCode !=null ? target.customCode.id : null}")
    Long getCustomCodeId();

    @Value("#{target.warehouse !=null ? target.warehouse.id : null}")
    Long getWarehouseId();

    @Value("#{target.client !=null ? target.client.id : null}")
    Long getClientId();

    @Value("#{target.provider !=null ? target.provider.id : null}")
    Long getProviderId();

    @Value("#{target.cargoType !=null ? target.cargoType.id : null}")
    Long getCargoTypeId();

    @Value("#{target.tariff !=null ? target.tariff.id : null}")
    Long getTariffId();

    @Value("#{target.cargos}")
    List<CargoProjection> getCargoDtos();

}
