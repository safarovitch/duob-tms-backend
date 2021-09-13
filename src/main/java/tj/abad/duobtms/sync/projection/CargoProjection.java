package tj.abad.duobtms.sync.projection;

public interface CargoProjection {
    String getId();

    String getBarcode();

    Long getSyncDate();

    Long getIncomeCargoId();
}
