package tj.abad.duobtms.sync.projection;

import com.fasterxml.jackson.annotation.JsonProperty;

public interface CargoTypeProjection extends CommonProjection {

    String getName();

    @JsonProperty(value = "manualPrice")
    boolean ismanual_price();

    @JsonProperty(value = "negotiatedPrice")
    boolean isnegotiated_price();

    @JsonProperty(value = "calculationRateWeight")
    boolean iscalculation_rate_weight();

    boolean isDiscount();

    @JsonProperty(value = "defaultValue")
    boolean getdefault_value();

}
