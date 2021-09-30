package tj.abad.duobtms.sync.projection;

import org.springframework.beans.factory.annotation.Value;

import java.util.Date;

public interface RoadSyncProjection {

    @Value("#{target?.truck.id ?: null}")
    Long getTruckId();

    @Value("#{target?.driver.id ?: null}")
    Long getDriverId();

    boolean isPrivateTruck();

    boolean isWithTrailer();

    boolean isStatus();

    Date getDepartureDate();

    Date getArrivalDate();

    String getRoad();

    String getDescription();

    Double getRefuelingOnWay();

    Double getRefuelingOnBase();

    Double getSpeedometerBefore();

    Double getSpeedometerAfter();

    Double getTotalKmDeparture();

    Double getTotalKmArrival();

    Double getKmDepartureWithCargo();

    Double getKmArrivalWithCargo();

    Double getArrivalCargoWeight();

    Double getDepartureCargoWeight();

    Double getArrivalTrailerCargoWeight();

    Double getDepartureTrailerCargoWeight();

    Double getContractPriceUsd();

    Double getContractPriceTjs();

    Double getDriverPriceUsd();

    Double getDriverPriceTjs();

    Double getRoadCostsUsd();

    Double getRoadCostsTjs();

    Double getRoadPriceUsd();

    Double getRoadPriceTjs();

    Double getRetentionUsd();

    Double getRetentionTjs();

    Double getFuelBalanceBeforeDeparture();

    Double getAdditionalFuelOutcome();


}
