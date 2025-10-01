package tj.abad.duobtms.database.model;

import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.Where;

import javax.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Setter
@Getter
@NoArgsConstructor
@Entity
@Table(name = "trucks")
@SQLDelete(sql = "UPDATE trucks SET deleted = true WHERE id=?")
@Where(clause = "deleted = false")
public class Truck extends AbstractEntity {
    @Column(unique = true)
    private String number;
    private String model;
    private Double tankCapacity;
    private Double liftingCapacity;
    private Double totalBodyCapacity;
    @Column(columnDefinition = "numeric(10, 2)")
    private BigDecimal residueOfTank;
    @Column(columnDefinition = "numeric(10, 2)")
    private Double weight;
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "trailer_id")
    private Trailer trailer;
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "driver_id")
    private Driver driver;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "type_id")
    private TruckType type;
    @OneToMany(mappedBy = "truck", fetch = FetchType.LAZY)
    private List<Road> roads = new ArrayList<>();

    @Builder(builderMethodName = "truckBuilder")
    public Truck(Long id, boolean deleted, LocalDateTime createdDate, LocalDateTime updatedDate, String number,
                 String model, Double tankCapacity, Double liftingCapacity, Double totalBodyCapacity,
                 BigDecimal residueOfTank, Double weight, Trailer trailer, Driver driver, TruckType type) {
        super(id, deleted, createdDate, updatedDate);
        this.number = number;
        this.model = model;
        this.tankCapacity = tankCapacity;
        this.liftingCapacity = liftingCapacity;
        this.totalBodyCapacity = totalBodyCapacity;
        this.residueOfTank = residueOfTank;
        this.weight = weight;
        this.trailer = trailer;
        this.driver = driver;
        this.type = type;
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
