package tj.abad.duobtms.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RoadDto extends AbstractDto {
    Long truckId;
    boolean withTrailer;
    Long driverId;
    boolean privateTruck;
    boolean status;
    @JsonFormat(pattern = "yyyy-MM-dd")
    Date departureDate;
    @JsonFormat(pattern = "yyyy-MM-dd")
    Date arrivalDate;
    String road;
    String description;
    Double refuelingOnWay = 0.0;
    Double refuelingOnBase = 0.0;
    Double speedometerBefore = 0.0;
    Double speedometerAfter = 0.0;
    Double totalKmDeparture = 0.0;
    Double totalKmArrival = 0.0;
    Double kmDepartureWithCargo = 0.0;
    Double kmArrivalWithCargo = 0.0;
    Double arrivalCargoWeight = 0.0;
    Double departureCargoWeight = 0.0;
    Double arrivalTrailerCargoWeight = 0.0;
    Double departureTrailerCargoWeight = 0.0;
    Double contractPriceUsd = 0.0;
    Double contractPriceTjs = 0.0;
    Double driverPriceUsd = 0.0;
    Double driverPriceTjs = 0.0;
    Double roadCostsUsd = 0.0;
    Double roadCostsTjs = 0.0;
    Double roadPriceUsd = 0.0;
    Double roadPriceTjs = 0.0;
    Double retentionUsd = 0.0;
    Double retentionTjs = 0.0;
    Double fuelBalanceBeforeDeparture = 0.0;
    Double additionalFuelOutcome = 0.0;

    @Builder(builderMethodName = "roadDtoBuilder")
    public RoadDto(Long id, LocalDateTime createdDate, LocalDateTime updatedDate, Long truckId, boolean withTrailer, Long driverId, boolean privateTruck, boolean status, Date departureDate,
                   Date arrivalDate, String road, String description, Double refuelingOnWay, Double refuelingOnBase, Double speedometerBefore, Double speedometerAfter, Double totalKmDeparture,
                   Double totalKmArrival, Double kmDepartureWithCargo, Double kmArrivalWithCargo, Double arrivalCargoWeight, Double departureCargoWeight, Double arrivalTrailerCargoWeight, Double departureTrailerCargoWeight,
                   Double contractPriceUsd, Double contractPriceTjs, Double driverPriceUsd, Double driverPriceTjs, Double roadCostsUsd, Double roadCostsTjs, Double roadPriceUsd, Double roadPriceTjs,
                   Double retentionUsd, Double retentionTjs, Double fuelBalanceBeforeDeparture, Double additionalFuelOutcome) {
        super(id, createdDate, updatedDate);
        this.truckId = truckId;
        this.withTrailer = withTrailer;
        this.driverId = driverId;
        this.privateTruck = privateTruck;
        this.status = status;
        this.departureDate = departureDate;
        this.arrivalDate = arrivalDate;
        this.road = road;
        this.description = description;
        this.refuelingOnWay = refuelingOnWay;
        this.refuelingOnBase = refuelingOnBase;
        this.speedometerBefore = speedometerBefore;
        this.speedometerAfter = speedometerAfter;
        this.totalKmDeparture = totalKmDeparture;
        this.totalKmArrival = totalKmArrival;
        this.kmDepartureWithCargo = kmDepartureWithCargo;
        this.kmArrivalWithCargo = kmArrivalWithCargo;
        this.arrivalCargoWeight = arrivalCargoWeight;
        this.departureCargoWeight = departureCargoWeight;
        this.arrivalTrailerCargoWeight = arrivalTrailerCargoWeight;
        this.departureTrailerCargoWeight = departureTrailerCargoWeight;
        this.contractPriceUsd = contractPriceUsd;
        this.contractPriceTjs = contractPriceTjs;
        this.driverPriceUsd = driverPriceUsd;
        this.driverPriceTjs = driverPriceTjs;
        this.roadCostsUsd = roadCostsUsd;
        this.roadCostsTjs = roadCostsTjs;
        this.roadPriceUsd = roadPriceUsd;
        this.roadPriceTjs = roadPriceTjs;
        this.retentionUsd = retentionUsd;
        this.retentionTjs = retentionTjs;
        this.fuelBalanceBeforeDeparture = fuelBalanceBeforeDeparture;
        this.additionalFuelOutcome = additionalFuelOutcome;
    }
}
