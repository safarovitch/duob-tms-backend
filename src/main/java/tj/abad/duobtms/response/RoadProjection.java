package tj.abad.duobtms.response;

import com.fasterxml.jackson.annotation.JsonFormat;
import org.springframework.beans.factory.annotation.Value;
import tj.abad.duobtms.database.projection.DriverOptionProjection;
import tj.abad.duobtms.database.projection.TrailerOptionProjection;
import tj.abad.duobtms.database.projection.TruckOptionProjection;

import java.util.Date;

public interface RoadProjection {
    Long getId();

    boolean isDeleted();

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd.MM.yyyy", timezone = "Asia/Dushanbe")
    Date getCreatedDate();

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd.MM.yyyy", timezone = "Asia/Dushanbe")
    Date getUpdatedDate();

    @Value("#{target.truck != null ? target.truck : null}")
    TruckOptionProjection getTruck();

    @Value(value = "#{@roadUtils.total(target.totalKmArrival, target.totalKmDeparture)}")
    Double getTotalKmInFact();

    @Value(value = "#{@roadUtils.difference(target.speedometerAfter, target.speedometerBefore)}")
    Double getTotalKmInSpeedometer();

    @Value(value = "#{@roadUtils.difference(@roadUtils.difference(target.speedometerAfter, target.speedometerBefore), @roadUtils.total(target.totalKmArrival, target.totalKmDeparture))}")
    Double getSpeedometerDifference();

    @Value(value = "#{@roadUtils.totalContractPrice(target.contractPriceTjs, target.roadCostsTjs, target.roadPriceTjs, target.retentionTjs, target.driverPriceTjs)}")
    Double getTotalContractPriceTjs();

    @Value(value = "#{@roadUtils.totalContractPrice(target.contractPriceUsd, target.roadCostsUsd, target.roadPriceUsd, target.retentionUsd, target.driverPriceUsd)}")
    Double getTotalContractPriceUsd();

    @Value(value = "#{target.truck != null ? @roadUtils.fuelOutcome(target.kmDepartureWithCargo, target.departureCargoWeight, target.truck.type.shippingNormWithCargo) : 0.0}")
    Double getFuelOutcomeDepartureWithCargo();

    @Value(value = "#{target.truck != null ? @roadUtils.fuelOutcome(target.totalKmDeparture, 0.0, target.truck.type.shippingNormWithoutCargo) : 0.0}")
    Double getFuelOutcomeDepartureWithoutCargo();

    @Value(value = "#{target.truck != null ? @roadUtils.fuelOutcome(target.kmDepartureWithCargo, target.departureTrailerCargoWeight, target.truck.type.shippingNormTrailer) : 0.0}")
    Double getFuelOutcomeDepartureWithTrailer();

    @Value(value = "#{target.truck != null ? @roadUtils.fuelOutcome(target.kmArrivalWithCargo, target.arrivalCargoWeight, target.truck.type.returnNormWithCargo) : 0.0}")
    Double getFuelOutcomeArrivalWithCargo();

    @Value(value = "#{target.truck != null ? @roadUtils.fuelOutcome(target.totalKmArrival, 0.0, target.truck.type.returnNormWithoutCargo) : 0.0}")
    Double getFuelOutcomeArrivalWithoutCargo();

    @Value(value = "#{target.truck != null ? @roadUtils.fuelOutcome(target.totalKmArrival, target.arrivalTrailerCargoWeight, target.truck.type.returnNormTrailerWithCargo) : 0.0}")
    Double getFuelOutcomeArrivalWithCargoAndTrailer();

    @Value(value = "#{target.truck != null ? @roadUtils.totalRefueling(target.fuelBalanceBeforeDeparture, target.refuelingOnWay, target.refuelingOnBase) : 0.0}")
    Double getTotalRefueling();

    @Value(value = "#{target.truck != null ? @roadUtils.totalFuelOutcome(@roadUtils.fuelOutcome(target.kmDepartureWithCargo, target.departureCargoWeight, target.truck.type.shippingNormWithCargo), @roadUtils.fuelOutcome(target.totalKmDeparture, 0.0, target.truck.type.shippingNormWithoutCargo), @roadUtils.fuelOutcome(target.kmDepartureWithCargo, target.departureTrailerCargoWeight, target.truck.type.shippingNormTrailer)):0.0}")
    Double getTotalFuelOutcomeDeparture();

    @Value(value = "#{target.truck != null ? @roadUtils.totalFuelOutcome(@roadUtils.fuelOutcome(target.kmArrivalWithCargo, target.arrivalCargoWeight, target.truck.type.returnNormWithCargo), @roadUtils.fuelOutcome(target.totalKmArrival, 0.0, target.truck.type.returnNormWithoutCargo), @roadUtils.fuelOutcome(target.totalKmArrival, target.arrivalTrailerCargoWeight, target.truck.type.returnNormTrailerWithCargo)) : 0.0}")
    Double getTotalFuelOutcomeArrival();

    @Value(value = "#{target.truck != null ? @roadUtils.total(@roadUtils.totalFuelOutcome(@roadUtils.fuelOutcome(target.kmArrivalWithCargo, target.arrivalCargoWeight, target.truck.type.returnNormWithCargo), @roadUtils.fuelOutcome(target.totalKmArrival, 0.0, target.truck.type.returnNormWithoutCargo), @roadUtils.fuelOutcome(target.totalKmArrival, target.arrivalTrailerCargoWeight, target.truck.type.returnNormTrailerWithCargo)), @roadUtils.totalFuelOutcome(@roadUtils.fuelOutcome(target.kmDepartureWithCargo, target.departureCargoWeight, target.truck.type.shippingNormWithCargo), @roadUtils.fuelOutcome(target.totalKmDeparture, 0.0, target.truck.type.shippingNormWithoutCargo), @roadUtils.fuelOutcome(target.kmDepartureWithCargo, target.departureTrailerCargoWeight, target.truck.type.shippingNormTrailer))) : 0.0}")
    Double getTotalFuelOutcome();

    @Value("#{target.truck != null && target.truck.trailer != null ? target.truck.trailer : null}")
    TrailerOptionProjection getTrailer();

    @Value("#{target.truck != null && target.truck.driver != null ? target.truck.driver : null}")
    DriverOptionProjection getDriver();

    @Value(value = "#{target.truck != null ? @roadUtils.tankBalanceAfterArrival(@roadUtils.totalRefueling(target.fuelBalanceBeforeDeparture, target.refuelingOnWay, target.refuelingOnBase), @roadUtils.total(@roadUtils.totalFuelOutcome(@roadUtils.fuelOutcome(target.kmArrivalWithCargo, target.arrivalCargoWeight, target.truck.type.returnNormWithCargo), @roadUtils.fuelOutcome(target.totalKmArrival, 0.0, target.truck.type.returnNormWithoutCargo), @roadUtils.fuelOutcome(target.totalKmArrival, target.arrivalTrailerCargoWeight, target.truck.type.returnNormTrailerWithCargo)), @roadUtils.totalFuelOutcome(@roadUtils.fuelOutcome(target.kmDepartureWithCargo, target.departureCargoWeight, target.truck.type.shippingNormWithCargo), @roadUtils.fuelOutcome(target.totalKmDeparture, 0.0, target.truck.type.shippingNormWithoutCargo), @roadUtils.fuelOutcome(target.kmDepartureWithCargo, target.departureTrailerCargoWeight, target.truck.type.shippingNormTrailer))), target.additionalFuelOutcome) : 0.0}")
    Double getTankBalanceAfterArrival();

    boolean getWithTrailer();

    boolean getPrivateTruck();

    boolean getStatus();

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd", timezone = "Asia/Dushanbe")
    Date getDepartureDate();

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd", timezone = "Asia/Dushanbe")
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

    Double getAdditionalFuelOutcome();

    Double getFuelBalanceBeforeDeparture();
}

