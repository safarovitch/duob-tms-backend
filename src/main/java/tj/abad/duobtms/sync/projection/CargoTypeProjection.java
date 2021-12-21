package tj.abad.duobtms.sync.projection;

public interface CargoTypeProjection extends CommonProjection {

    String getName();

    boolean isManualPrice();

    boolean isNegotiatedPrice();

    boolean isCalculationRateWeight();

    boolean isDiscount();

    boolean getDefaultValue();

}
