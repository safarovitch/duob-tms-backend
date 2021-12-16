package tj.abad.duobtms.sync.projection;

public interface CustomsCodeProjection extends CommonProjection {

    String getCode();

    double getPrice();

    double getBaseRate();

    double getVat();

    double getTotalPrice();

    String getDescription();

    String getUnit();

    Long getProductId();

    boolean getDefaultValue();
}
