package tj.abad.duobtms.response;

import org.springframework.beans.factory.annotation.Value;
import tj.abad.duobtms.sync.projection.CargoProjection;

import java.util.List;

public interface ClientCargosProjection {
    Long getId();

    @Value("#{target.product != null ? target.product.name : null}")
    String getProductName();

    @Value("#{target.cargoType != null ? target.cargoType.name : null}")
    String getCargoTypeName();

    Long getLengthCargo();

    Long getWidthCargo();

    Long getHeightCargo();

    Long getTotalVolume();

    Long getTotalWeight();

    Long getAmount();

    @Value(value = "#{@clientUtils.getDueDay(target.warehouse, target.createdDate)}")
    Long getDueDays();

    default Boolean getStatus() {
        return true;
    }

    @Value("#{!target.groupCargo ? target.cargos[0].barcode : '-'}")
    String getBarcode();

    @Value("#{target.cargos}")
    List<CargoProjection> getCargos();
}


