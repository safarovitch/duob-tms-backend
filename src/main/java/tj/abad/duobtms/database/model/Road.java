package tj.abad.duobtms.database.model;

import lombok.*;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.Where;

import javax.persistence.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Objects;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "roads")
@SQLDelete(sql = "UPDATE roads SET deleted = true WHERE id=?")
@Where(clause = "deleted = false")
public class Road extends AbstractEntity {
    @ManyToOne
    @JoinColumn(name = "truck_id")
    private Truck truck;
    @ManyToOne
    @JoinColumn(name = "driver_id")
    private Driver driver;
    @OneToMany(mappedBy = "road", fetch = FetchType.LAZY)
    private List<Cargo> cargo=new ArrayList<>();
    private boolean privateTruck;
    private boolean withTrailer;
    private boolean status;
    private Date departureDate;
    private Date arrivalDate;
    private String road;
    private String description;
    private Double refuelingOnWay;
    private Double refuelingOnBase;
    private Double speedometerBefore;
    private Double speedometerAfter;
    private Double totalKmDeparture;
    private Double totalKmArrival;
    private Double kmDepartureWithCargo;
    private Double kmArrivalWithCargo;
    private Double arrivalCargoWeight;
    private Double departureCargoWeight;
    private Double arrivalTrailerCargoWeight;
    private Double departureTrailerCargoWeight;
    private Double contractPriceUsd;
    private Double contractPriceTjs;
    private Double driverPriceUsd;
    private Double driverPriceTjs;
    private Double roadCostsUsd;
    private Double roadCostsTjs;
    private Double roadPriceUsd;
    private Double roadPriceTjs;
    private Double retentionUsd;
    private Double retentionTjs;
    private Double fuelBalanceBeforeDeparture;
    private Double additionalFuelOutcome;

    @Builder(builderMethodName = "roadBuilder")
    public Road(Long id, boolean deleted, LocalDateTime createdDate, LocalDateTime updatedDate, Truck truck, Driver driver, boolean privateTruck,
                boolean withTrailer, boolean status, Date departureDate, Date arrivalDate, String road, String description, Double refuelingOnWay,
                Double refuelingOnBase, Double speedometerBefore, Double speedometerAfter, Double totalKmDeparture, Double totalKmArrival, Double kmDepartureWithCargo, Double kmArrivalWithCargo,
                Double arrivalCargoWeight, Double departureCargoWeight, Double arrivalTrailerCargoWeight, Double departureTrailerCargoWeight, Double contractPriceUsd, Double contractPriceTjs,
                Double driverPriceUsd, Double driverPriceTjs, Double roadCostsUsd, Double roadCostsTjs, Double roadPriceUsd, Double roadPriceTjs, Double retentionUsd,
                Double retentionTjs, Double fuelBalanceBeforeDeparture, Double additionalFuelOutcome, Double tankBalanceAfterArrival) {
        super(id, deleted, createdDate, updatedDate);
        this.truck = truck;
        this.driver = driver;
        this.privateTruck = privateTruck;
        this.withTrailer = withTrailer;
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
        if (!super.equals(o)) return false;
        return true;
    }

    @Override
    public int hashCode() {
        return super.hashCode();
    }
}
