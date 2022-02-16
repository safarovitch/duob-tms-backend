package tj.abad.duobtms.response;

import org.springframework.beans.factory.annotation.Value;
import tj.abad.duobtms.database.model.RoadStatus;

import java.util.List;

public interface RoadIncomeCargosProjection {
    Long getId();

    @Value("#{target.product != null ? target.product.name : null}")
    String getProductName();

    @Value("#{target.cargoType != null ? target.cargoType.name : null}")
    String getCargoTypeName();

    @Value("#{target.client != null ? target.client.code : null}")
    String getClientCode();

    double getLengthCargo();

    double getWidthCargo();

    double getHeightCargo();

    double getTotalVolume();

    double getTotalWeight();

    double getAmount();

    default RoadStatus getStatus() {
        return RoadStatus.COMPLETED;
    }

    @Value("#{!target.groupCargo ? target.cargos[0].barcode : '-'}")
    String getBarcode();

    @Value("#{target.cargos}")
//    @Value(value = "#{@clientUtils.getCargos(target.cargos, target.road)}")
    List<RoadCargoProjection> getCargos();
}


