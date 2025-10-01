package tj.abad.duobtms.response;

import com.fasterxml.jackson.annotation.JsonFormat;
import org.springframework.beans.factory.annotation.Value;
import tj.abad.duobtms.database.model.RoadStatus;
import tj.abad.duobtms.database.projection.DriverOptionProjection;
import tj.abad.duobtms.database.projection.TrailerOptionProjection;
import tj.abad.duobtms.database.projection.TruckOptionProjection;

import java.util.Date;

public interface RoadProjection {
    //MAIN
    Long getId();

    boolean isDeleted();

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd.MM.yyyy", timezone = "Asia/Dushanbe")
    Date getCreatedDate();

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd.MM.yyyy", timezone = "Asia/Dushanbe")
    Date getUpdatedDate();

    @Value("#{target.cargo.size()}")
    int getCargoCount();

    @Value("#{target.truck != null ? target.truck : null}")
    TruckOptionProjection getTruck();

    @Value("#{target.truck != null && target.truck.trailer != null ? target.truck.trailer : null}")
    TrailerOptionProjection getTrailer();

    String getContainerNumber();

    String getPrivateTruckNumber();

    @Value("#{target.truck != null && target.truck.driver != null ? target.truck.driver : null}")
    DriverOptionProjection getDriver();

    boolean getWithTrailer();

    boolean getPrivateTruck();

    RoadStatus getStatus();

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd", timezone = "Asia/Dushanbe")
    Date getDepartureDate();

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd", timezone = "Asia/Dushanbe")
    Date getArrivalDate();

    String getRoad();

    String getDescription();

    //MILEAGE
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

    @Value(value = "#{@roadUtils.total(target.totalKmArrival, target.totalKmDeparture)}")
    Double getTotalKmInFact();

    @Value(value = "#{@roadUtils.difference(target.speedometerAfter, target.speedometerBefore)}")
    Double getTotalKmInSpeedometer();

    @Value(value = "#{@roadUtils.difference(@roadUtils.total(target.totalKmArrival, target.totalKmDeparture), @roadUtils.difference(target.speedometerAfter, target.speedometerBefore))}")
    Double getSpeedometerDifference();

    //MONEY
    Double getContractPriceUsd();

    Double getContractPriceTjs();

    Double getDriverPriceUsd();

    Double getDriverPriceTjs();

    Double getRoadCostsUsd();

    Double getRoadCostsTjs();

    Double getRoadPriceUsd();

    Double getRoadPriceTjs();

    @Value(value = "#{@roadUtils.refuelingOnRoadPriceUsd(target.id)}")
    Double getRefuelingOnRoadPriceUsd();

    @Value(value = "#{@roadUtils.refuelingOnRoadPriceTjs(target.id)}")
    Double getRefuelingOnRoadPriceTjs();

    Double getRetentionUsd();

    Double getRetentionTjs();

    @Value(value = "#{@roadUtils.totalContractPrice(target.roadCostsTjs, target.roadPriceTjs, target.retentionTjs, target.driverPriceTjs, @roadUtils.refuelingOnRoadPriceTjs(target.id))}")
    Double getTotalContractPriceTjs();

    @Value(value = "#{@roadUtils.totalContractPrice(target.roadCostsUsd, target.roadPriceUsd, target.retentionUsd, target.driverPriceUsd, @roadUtils.refuelingOnRoadPriceUsd(target.id))}")
    Double getTotalContractPriceUsd();

    //FUEL

    Double getFuelBalanceBeforeDeparture();

    @Value(value = "#{@roadUtils.refuelingOnBase(target)}")
    Double getRefuelingOnBase();

    @Value(value = "#{@roadUtils.refuelingOnRoad(target)}")
    Double getRefuelingOnWay();

    @Value(value = "#{@roadUtils.additionalRefueling(target)}")
    Double getAdditionalFuelOutcome();

    @Value(value = "#{@roadUtils.totalRefueling(target)}")
    Double getTotalRefueling();

    @Value(value = "#{@roadUtils.getFuelOutcomeDepartureWithoutCargo(target)}")
    Double getFuelOutcomeDepartureWithoutCargo();

    @Value(value = "#{@roadUtils.getFuelOutcomeDepartureWithCargo(target)}")
    Double getFuelOutcomeDepartureWithCargo();

    @Value(value = "#{@roadUtils.getFuelOutcomeDepartureWithTrailer(target)}")
    Double getFuelOutcomeDepartureWithTrailer();

    @Value(value = "#{@roadUtils.getTotalFuelOutcomeDeparture(target)}")
    Double getTotalFuelOutcomeDeparture();

    @Value(value = "#{@roadUtils.getFuelOutcomeArrivalWithoutCargo(target)}")
    Double getFuelOutcomeArrivalWithoutCargo();

    @Value(value = "#{@roadUtils.getFuelOutcomeArrivalWithCargo(target)}")
    Double getFuelOutcomeArrivalWithCargo();

    @Value(value = "#{@roadUtils.getFuelOutcomeArrivalWithCargoAndTrailer(target)}")
    Double getFuelOutcomeArrivalWithCargoAndTrailer();

    @Value(value = "#{@roadUtils.getTotalFuelOutcomeArrival(target)}")
    Double getTotalFuelOutcomeArrival();

    @Value(value = "#{@roadUtils.getTotalFuelOutcome(target)}")
    Double getTotalFuelOutcome();

    @Value(value = "#{@roadUtils.getTankBalanceAfterArrival(target)}")
    Double getTankBalanceAfterArrival();

    @Value(value = "#{@roadUtils.getTotalWeightFromRoad(target) != null ? @roadUtils.round(@roadUtils.getTotalWeightFromRoad(target), 3) : 0.0}")
    Double getTotalWeight();

    @Value(value = "#{@roadUtils.getTotalVolumeFromRoad(target) != null ? @roadUtils.round(@roadUtils.getTotalVolumeFromRoad(target), 3) : 0.0}")
    Double getTotalVolume();

    @Value(value = "#{@roadUtils.getTotalAmountFromRoad(target) != null ? @roadUtils.round(@roadUtils.getTotalAmountFromRoad(target), 3) : 0.0}")
    Double getTotalAmount();

    @Value(value = "#{@roadUtils.getTotalPlaceFromRoad(target) != null ? @roadUtils.round(@roadUtils.getTotalPlaceFromRoad(target), 3) : 0.0}")
    Double getTotalPlace();
}

