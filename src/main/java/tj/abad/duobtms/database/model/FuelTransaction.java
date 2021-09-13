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
    private Long fromTrack;
    private Long toTrack;
    private String description;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "warehouse_id")
    private Warehouse warehouse;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "employee_id")
    private User employee;

    public FuelTransaction(Long id, boolean deleted, LocalDateTime createdDate, LocalDateTime updatedDate,
                           TypeFuelTransaction type, double volume, Long fromTrack, Long toTrack, String description,
                           Warehouse warehouse, User employee) {
        super(id, deleted, createdDate, updatedDate);
        this.type = type;
        this.volume = volume;
        this.fromTrack = fromTrack;
        this.toTrack = toTrack;
        this.description = description;
        this.warehouse = warehouse;
        this.employee = employee;
    }

    @Builder(builderMethodName = "fuelTransactionBuilder")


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
