package tj.abad.duobtms.sync.projection;

import org.springframework.beans.factory.annotation.Value;

public interface CargoProjection {
    @Value("#{target.syncId}")
    String getId();

    String getBarcode();

    Long getSyncDate();
    @Value("#{target.incomeCargo.syncId}")
    String getIncomeCargoId();
}
