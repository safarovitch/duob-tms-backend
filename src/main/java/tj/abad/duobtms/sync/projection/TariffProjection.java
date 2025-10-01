package tj.abad.duobtms.sync.projection;

import com.fasterxml.jackson.annotation.JsonProperty;

public interface TariffProjection extends CommonProjection {
    String getName();

    String getDescription();

    @JsonProperty(value = "cubedPrice")
    double getcubed_price();

    @JsonProperty(value = "kgNegotiatedPrice")
    double getkg_negotiated_price();

    @JsonProperty(value = "kgPrice")
    double getkg_price();

    @JsonProperty(value = "bottomMassInCube")
    double getbottom_mass_in_cube();

    @JsonProperty(value = "middleMassInCube")
    double getmiddle_mass_in_cube();

    @JsonProperty(value = "topMassInCube")
    double gettop_mass_in_cube();

    @JsonProperty(value = "bottomDiscount")
    double getbottom_discount();

    @JsonProperty(value = "middleDiscount")
    double getmiddle_discount();

    @JsonProperty(value = "kgNormInCube")
    double getkg_norm_in_cube();

    @JsonProperty(value = "maxRoadMassInCube")
    double getmax_road_mass_in_cube();

    @JsonProperty(value = "maxRoadCube")
    double getmax_road_cube();

    @JsonProperty(value = "maxRoadMass")
    double getmax_road_mass();

    @JsonProperty(value = "totalMass")
    double gettotal_mass();

    @JsonProperty(value = "totalCube")
    double gettotal_cube();

    @JsonProperty(value = "totalPrice")
    double gettotal_price();

    @JsonProperty(value = "warehouseId")
    Long getwarehouse_id();
    @JsonProperty(value = "defaultValue")
    boolean getdefault_value();
}
