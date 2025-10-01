package tj.abad.duobtms.response;

import org.springframework.beans.factory.annotation.Value;
import tj.abad.duobtms.sync.projection.CargoProjection;

import java.math.BigDecimal;
import java.util.List;

public interface ClientCargosProjection {
    Long getId();

    @Value("#{target.product != null ? target.product.name : null}")
    String getProductName();

    @Value("#{target.cargoType != null ? target.cargoType.name : null}")
    String getCargoTypeName();

    @Value("#{@roadUtils.round(target.lengthCargo, 3)}")
    BigDecimal getLengthCargo();

    @Value("#{@roadUtils.round(target.widthCargo, 3)}")
    BigDecimal getWidthCargo();

    @Value("#{@roadUtils.round(target.heightCargo, 3)}")
    BigDecimal getHeightCargo();

    @Value("#{@roadUtils.round(target.totalVolume, 3)}")
    BigDecimal getTotalVolume();

    @Value("#{@roadUtils.round(target.totalWeight, 3)}")
    BigDecimal getTotalWeight();

    @Value("#{@roadUtils.round(target.amount, 3)}")
    BigDecimal getAmount();

    default Boolean getStatus() {
        return true;
    }

    @Value("#{!target.groupCargo ? target.cargos[0].barcode : '-'}")
    String getBarcode();

    @Value("#{target.cargos}")
    List<CargoProjection> getCargos();
}


