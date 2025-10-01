package tj.abad.duobtms.sync.projection;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.LocalDateTime;

public interface IncomeCargoSyncProjection {

    @JsonProperty(value = "id")
    String getsync_id();

    boolean isDeleted();

    boolean isArchived();

    @JsonProperty(value = "createdDate")
    LocalDateTime getcreated_date();

    @JsonProperty(value = "updatedDate")
    LocalDateTime getupdated_date();

    @JsonProperty(value = "syncDate")
    Long getsync_date();

    @JsonProperty(value = "weightCargo")
    double getweight_cargo();

    @JsonProperty(value = "lengthCargo")
    double getlength_cargo();

    @JsonProperty(value = "widthCargo")
    double getwidth_cargo();

    @JsonProperty(value = "heightCargo")
    double getheight_cargo();

    @JsonProperty(value = "groupCargo")
    boolean isgroup_cargo();

    @JsonProperty(value = "qtyInGroup")
    int getqty_in_group();

    @JsonProperty(value = "typeCalculation")
    String gettype_calculation();

    @JsonProperty(value = "priceOne")
    double getprice_one();

    @JsonProperty(value = "totalWeight")
    double gettotal_weight();

    double getDiscount();

    double getAmount();

    @JsonProperty(value = "priceOneVolume")
    double getprice_one_volume();

    @JsonProperty(value = "totalVolume")
    double gettotal_volume();

    @JsonProperty(value = "createdBy")
    Long getcreated_by();

    @JsonProperty(value = "updatedBy")
    String getupdated_by();

    @JsonProperty(value = "productId")
    Long getproduct_id();

    @JsonProperty(value = "customCodeId")
    Long getcustom_code_id();

    @JsonProperty(value = "warehouseId")
    Long getwarehouse_id();

    @JsonProperty(value = "clientId")
    Long getclient_id();

    @JsonProperty(value = "providerId")
    Long getprovider_id();

    @JsonProperty(value = "cargoTypeId")
    Long getcargo_type_id();

    @JsonProperty(value = "tariffId")
    Long gettariff_id();

}
