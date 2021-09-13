package tj.abad.duobtms.database.model;

import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.persistence.*;
import java.time.LocalDateTime;
import java.util.Objects;

@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "fuel_transactions")
public class FuelTransaction extends AbstractEntity {
    @Enumerated(EnumType.STRING)
    private TypeFuelTransaction type;
    private double volume;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "from_truck")
    private Truck fromTruck;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "to_truck")
    private Truck toTruck;
    private String description;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "warehouse_id")
    private Warehouse warehouse;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "employee_id")
    private User employee;

    @Builder(builderMethodName = "fuelTransactionBuilder")
    public FuelTransaction(Long id, boolean deleted, LocalDateTime createdDate, LocalDateTime updatedDate,
                           TypeFuelTransaction type, double volume, Truck fromTruck, Truck toTruck, String description,
                           Warehouse warehouse, User employee) {
        super(id, deleted, createdDate, updatedDate);
        this.type = type;
        this.volume = volume;
        this.fromTruck = fromTruck;
        this.toTruck = toTruck;
        this.description = description;
        this.warehouse = warehouse;
        this.employee = employee;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        FuelTransaction that = (FuelTransaction) o;
        return type == that.type;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), type);
    }
}
