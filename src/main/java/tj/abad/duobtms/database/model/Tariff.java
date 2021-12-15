package tj.abad.duobtms.database.model;

import lombok.*;
import org.hibernate.annotations.ColumnDefault;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.Where;

import javax.persistence.*;
import java.time.LocalDateTime;
import java.util.Objects;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "tariffs")
@SQLDelete(sql = "UPDATE tariffs SET deleted = true WHERE id=?")
@Where(clause = "deleted = false")
public class Tariff extends AbstractEntity {
    @Column(unique = true)
    private String name;
    @Column(columnDefinition = "TEXT")
    private String description;

    private double cubedPrice;
    private double kgNegotiatedPrice;
    private double kgPrice;
    private double bottomMassInCube;
    private double middleMassInCube;
    private double topMassInCube;
    private double bottomDiscount;
    private double middleDiscount;
    private double kgNormInCube;
    private double maxRoadMassInCube;
    private double maxRoadCube;
    private double maxRoadMass;
    private double totalMass;
    private double totalCube;
    private double totalPrice;
    @ColumnDefault("false")
    private boolean defaultValue;

    @ManyToOne
    @JoinColumn(name = "warehouse_id")
    Warehouse warehouse;

    @ManyToOne
    @JoinColumn(name = "cargo_type_id")
    CargoType cargoType;

    @Builder(builderMethodName = "tariffBuilder")
    public Tariff(Long id, boolean deleted, LocalDateTime createdDate, LocalDateTime updatedDate, String name, String description, double cubedPrice,
                  double kgNegotiatedPrice, double kgPrice, double bottomMassInCube, double middleMassInCube, double topMassInCube, double bottomDiscount,
                  double middleDiscount, double kgNormInCube, double maxRoadMassInCube, double maxRoadCube, double totalMass, double totalCube,
                  double totalPrice, double maxRoadMass, Warehouse warehouse, CargoType cargoType, boolean defaultValue) {
        super(id, deleted, createdDate, updatedDate);
        this.name = name;
        this.description = description;
        this.cubedPrice = cubedPrice;
        this.kgNegotiatedPrice = kgNegotiatedPrice;
        this.kgPrice = kgPrice;
        this.bottomMassInCube = bottomMassInCube;
        this.middleMassInCube = middleMassInCube;
        this.topMassInCube = topMassInCube;
        this.bottomDiscount = bottomDiscount;
        this.middleDiscount = middleDiscount;
        this.kgNormInCube = kgNormInCube;
        this.maxRoadMassInCube = maxRoadMassInCube;
        this.maxRoadCube = maxRoadCube;
        this.totalMass = totalMass;
        this.totalCube = totalCube;
        this.totalPrice = totalPrice;
        this.maxRoadMass = maxRoadMass;
        this.warehouse = warehouse;
        this.cargoType = cargoType;
        this.defaultValue = defaultValue;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        Tariff tariff = (Tariff) o;
        return Objects.equals(name, tariff.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), name);
    }
}
