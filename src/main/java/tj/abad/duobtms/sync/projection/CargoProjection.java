package tj.abad.duobtms.sync.projection;

import org.springframework.beans.factory.annotation.Value;

public interface CargoProjection {
    @Value("#{target.syncId}")
    String getId();

    String getBarcode();
    @Value("#{target.road != null ? target.road.id : 0.0}")
    Long getRoadId();
    @Value("#{target.warehouse != null ? target.warehouse.id : 0.0}")
    Long getWarehouseId();

    String getDescription();

    Long getSyncDate();
    @Value("#{target.incomeCargo.syncId}")
    String getIncomeCargoId();
}
