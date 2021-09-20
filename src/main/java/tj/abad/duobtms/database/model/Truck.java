package tj.abad.duobtms.database.model;

import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.Fetch;
import org.hibernate.annotations.FetchMode;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.Where;
import tj.abad.duobtms.dto.TruckDto;

import javax.persistence.*;
import javax.validation.constraints.NotEmpty;
import java.time.LocalDateTime;
import java.util.Objects;

@Data
@NoArgsConstructor
@Entity
@Table(name = "trucks")
@SQLDelete(sql = "UPDATE trucks SET deleted = true WHERE id=?")
@Where(clause = "deleted = false")
public class Truck extends AbstractEntity {

    @Fetch(FetchMode.JOIN)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "type_id")
    private TruckType type;
    private Double tankCapacity;
    private Double liftingCapacity;
    @Column(unique = true)
    @NotEmpty
    private String number;
    private Double totalBodyCapacity;
    @Column(columnDefinition = "numeric(10, 2)")
    private double residueOfTank;
    @OneToOne(mappedBy = "truck")
    private Trailer trailer;

    @Builder(builderMethodName = "truckBuilder")
    public Truck(Long id, boolean deleted, LocalDateTime createdDate, LocalDateTime updatedDate, TruckType type, Double tankCapacity, Double liftingCapacity, String number, Double totalBodyCapacity, double residueOfTank) {
        super(id, deleted, createdDate, updatedDate);
        this.type = type;
        this.tankCapacity = tankCapacity;
        this.liftingCapacity = liftingCapacity;
        this.number = number;
        this.totalBodyCapacity = totalBodyCapacity;
        this.residueOfTank = residueOfTank;

    }

    public void apply(TruckDto truck) {
        setTankCapacity(truck.getTankCapacity());
        setLiftingCapacity(truck.getLiftingCapacity());
        setNumber(truck.getNumber());
        setTotalBodyCapacity(truck.getTotalBodyCapacity());
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        Truck truck = (Truck) o;
        return number.equals(truck.number);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), number);
    }
}
