package tj.abad.duobtms.dto;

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
    Date departureDate;
    Date arrivalDate;
    String road;
    String description;
    Double refuelingOnWay;
    Double refuelingOnBase;
    Double speedometerBefore;
    Double speedometerAfter;
    Double totalKmDeparture;
    Double totalKmArrival;
    Double kmDepartureWithCargo;
    Double arrivalCargoWeight;
    Double departureCargoWeight;
    Double arrivalTrailerCargoWeight;
    Double departureTrailerCargoWeight;
    Double contractPriceUsd;
    Double contractPriceTjs;
    Double driverPriceUsd;
    Double driverPriceTjs;
    Double roadCostsUsd;
    Double roadCostsTjs;
    Double roadPriceUsd;
    Double roadPriceTjs;
    Double retentionUsd;
    Double retentionTjs;

    @Builder(builderMethodName = "roadDtoBuilder")
    public RoadDto(Long id, LocalDateTime createdDate, LocalDateTime updatedDate, Long truckId, boolean withTrailer, Long driverId, boolean privateTruck, boolean status, Date departureDate,
                   Date arrivalDate, String road, String description, Double refuelingOnWay, Double refuelingOnBase, Double speedometerBefore, Double speedometerAfter, Double totalKmDeparture,
                   Double totalKmArrival, Double kmDepartureWithCargo, Double arrivalCargoWeight, Double departureCargoWeight, Double arrivalTrailerCargoWeight, Double departureTrailerCargoWeight,
                   Double contractPriceUsd, Double contractPriceTjs, Double driverPriceUsd, Double driverPriceTjs, Double roadCostsUsd, Double roadCostsTjs, Double roadPriceUsd, Double roadPriceTjs,
                   Double retentionUsd, Double retentionTjs) {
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
    }
}
