package tj.abad.duobtms.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.*;
import tj.abad.duobtms.database.model.RoadStatus;

import java.time.LocalDateTime;
import java.util.Date;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class RoadDto extends AbstractDto {
    private Long truckId;
    private boolean withTrailer;
    private boolean privateTruck;
    private String containerNumber;
    private String privateTruckNumber;
    private RoadStatus status;
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date departureDate;
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date arrivalDate;
    private String road;
    private String description;
    private Double refuelingOnWay = 0.0;
    private Double refuelingOnBase = 0.0;
    private Double speedometerBefore = 0.0;
    private Double speedometerAfter = 0.0;
    private Double totalKmDeparture = 0.0;
    private Double totalKmArrival = 0.0;
    private Double kmDepartureWithCargo = 0.0;
    private Double kmArrivalWithCargo = 0.0;
    private Double arrivalCargoWeight = 0.0;
    private Double departureCargoWeight = 0.0;
    private Double arrivalTrailerCargoWeight = 0.0;
    private Double departureTrailerCargoWeight = 0.0;
    private Double contractPriceUsd = 0.0;
    private Double contractPriceTjs = 0.0;
    private Double driverPriceUsd = 0.0;
    private Double driverPriceTjs = 0.0;
    private Double roadCostsUsd = 0.0;
    private Double roadCostsTjs = 0.0;
    private Double roadPriceUsd = 0.0;
    private Double roadPriceTjs = 0.0;
    private Double retentionUsd = 0.0;
    private Double retentionTjs = 0.0;
    private Double fuelBalanceBeforeDeparture = 0.0;
    private Double additionalFuelOutcome = 0.0;

    @Builder(builderMethodName = "roadDtoBuilder")
    public RoadDto(Long id, LocalDateTime createdDate, LocalDateTime updatedDate, Long truckId, boolean withTrailer,
                   boolean privateTruck, String containerNumber, String privateTruckNumber, RoadStatus status, Date departureDate, Date arrivalDate, String road,
                   String description, Double refuelingOnWay, Double refuelingOnBase, Double speedometerBefore,
                   Double speedometerAfter, Double totalKmDeparture, Double totalKmArrival, Double kmDepartureWithCargo,
                   Double kmArrivalWithCargo, Double arrivalCargoWeight, Double departureCargoWeight,
                   Double arrivalTrailerCargoWeight, Double departureTrailerCargoWeight, Double contractPriceUsd,
                   Double contractPriceTjs, Double driverPriceUsd, Double driverPriceTjs, Double roadCostsUsd,
                   Double roadCostsTjs, Double roadPriceUsd, Double roadPriceTjs, Double retentionUsd,
                   Double retentionTjs, Double fuelBalanceBeforeDeparture, Double additionalFuelOutcome) {
        super(id, createdDate, updatedDate);
        this.truckId = truckId;
        this.withTrailer = withTrailer;
        this.privateTruck = privateTruck;
        this.containerNumber = containerNumber;
        this.privateTruckNumber = privateTruckNumber;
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

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        return super.equals(o);
    }

    @Override
    public int hashCode() {
        return super.hashCode();
    }
}
