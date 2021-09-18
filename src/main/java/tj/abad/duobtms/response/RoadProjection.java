package tj.abad.duobtms.response;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import org.springframework.beans.factory.annotation.Value;

import java.time.LocalDateTime;
import java.util.Date;

public interface RoadProjection {
    Long getId();

    boolean isDeleted();

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd.MM.yyyy", timezone="Asia/Dushanbe")
    Date getCreatedDate();

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd.MM.yyyy", timezone="Asia/Dushanbe")
    Date getUpdatedDate();

    @Value("#{target.driver}")
    DriverProjection getDriver();

    @Value("#{target.truck}")
    TruckProjection getTruck();

    @Value(value = "#{@roadUtils.totalKmInFact(target.totalKmArrival, target.totalKmDeparture)}")
    Double getTotalKmInFact();

    @Value(value = "#{@roadUtils.fuelOutcome(target.kmDepartureWithCargo, )}")
    Double getFuelOutcomeDepartureWithCargo()
//    @Value("#{target.tru.getNumber()")
//    String trailerNumber;

    boolean getWithTrailer();

    boolean getPrivateTruck();

    boolean getStatus();

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd.MM.yyyy", timezone="Asia/Dushanbe")
    Date getDepartureDate();

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd.MM.yyyy", timezone="Asia/Dushanbe")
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
}

