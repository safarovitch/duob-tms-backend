package tj.abad.duobtms.sync.projection;

import com.fasterxml.jackson.annotation.JsonProperty;

public interface CustomsCodeProjection extends CommonProjection {

    String getCode();

    double getPrice();

    @JsonProperty(value = "baseRate")
    double getbase_rate();

    double getVat();

    @JsonProperty(value = "totalPrice")
    double gettotal_price();

    String getDescription();

    String getUnit();

    @JsonProperty(value = "productId")
    Long getproduct_id();

    @JsonProperty(value = "defaultValue")
    boolean getdefault_value();
}
