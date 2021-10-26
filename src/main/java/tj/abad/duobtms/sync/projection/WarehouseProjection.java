package tj.abad.duobtms.sync.projection;

public interface WarehouseProjection extends CommonProjection {
    String getName();

    double getFuelBalance();

    boolean isDestination();
}
