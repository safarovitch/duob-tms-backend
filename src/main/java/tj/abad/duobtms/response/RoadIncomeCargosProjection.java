package tj.abad.duobtms.response;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import org.springframework.beans.factory.annotation.Value;
import tj.abad.duobtms.database.model.RoadStatus;
import tj.abad.duobtms.utils.annotations.DoubleContextualSerializer;
import tj.abad.duobtms.utils.annotations.Precision;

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

    @JsonSerialize(using = DoubleContextualSerializer.class)
    @Precision(precision = 3)
    double getTotalVolume();

    @JsonSerialize(using = DoubleContextualSerializer.class)
    @Precision(precision = 2)
    double getTotalWeight();

    @JsonSerialize(using = DoubleContextualSerializer.class)
    @Precision(precision = 2)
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


