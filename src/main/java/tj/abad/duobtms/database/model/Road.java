package tj.abad.duobtms.database.model;

import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.Where;

import javax.persistence.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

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
    @OneToMany(mappedBy = "road", fetch = FetchType.LAZY)
    private List<Cargo> cargo = new ArrayList<>();
    private boolean privateTruck;
    private String containerNumber;
    private String privateTruckNumber;
    private boolean withTrailer;
    @Enumerated(EnumType.STRING)
    private RoadStatus status;
    private Date departureDate;
    private Date arrivalDate;
    private String road;
    private String description;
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
    @Column( columnDefinition = "BOOLEAN DEFAULT false")
    private boolean archived;
    @OneToMany(mappedBy = "road", fetch = FetchType.LAZY)
    private List<Fuel> fuels = new ArrayList<>();
    @OneToMany(mappedBy = "road", fetch = FetchType.LAZY)
    private List<Invoice> invoices = new ArrayList<>();

    @Builder(builderMethodName = "roadBuilder")
    public Road(Long id, boolean deleted, LocalDateTime createdDate, LocalDateTime updatedDate, Truck truck,
                boolean privateTruck, String containerNumber, String privateTruckNumber, boolean withTrailer, RoadStatus status, Date departureDate, Date arrivalDate, String road, String description, Double speedometerBefore, Double speedometerAfter, Double totalKmDeparture, Double totalKmArrival, Double kmDepartureWithCargo, Double kmArrivalWithCargo,
                Double arrivalCargoWeight, Double departureCargoWeight, Double arrivalTrailerCargoWeight, Double departureTrailerCargoWeight, Double contractPriceUsd, Double contractPriceTjs,
                Double driverPriceUsd, Double driverPriceTjs, Double roadCostsUsd, Double roadCostsTjs, Double roadPriceUsd, Double roadPriceTjs, Double retentionUsd,
                Double retentionTjs, Double fuelBalanceBeforeDeparture, boolean archived) {
        super(id, deleted, createdDate, updatedDate);
        this.truck = truck;
        this.privateTruck = privateTruck;
        this.containerNumber = containerNumber;
        this.privateTruckNumber = privateTruckNumber;
        this.withTrailer = withTrailer;
        this.status = status;
        this.departureDate = departureDate;
        this.arrivalDate = arrivalDate;
        this.road = road;
        this.description = description;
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
        this.archived = archived;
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
