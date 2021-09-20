package tj.abad.duobtms.database.model;


import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.*;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.Where;

import javax.persistence.*;
import javax.validation.constraints.NotEmpty;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;

@Setter
@Getter
@NoArgsConstructor
@Entity
@Table(name = "truck_types")
@SQLDelete(sql = "UPDATE truck_types SET deleted = true WHERE id=?")
@Where(clause = "deleted = false")
public class TruckType extends AbstractEntity {

    @NotEmpty
    private String name;
    @Column(columnDefinition = "numeric(8, 6)")
    private double shippingNormWithoutCargo;
    @Column(columnDefinition = "numeric(8, 6)")
    private double shippingNormWithCargo;
    @Column(columnDefinition = "numeric(8, 6)")
    private double shippingNormTrailer;
    @Column(columnDefinition = "numeric(8, 6)")
    private double returnNormWithoutCargo;
    @Column(columnDefinition = "numeric(8, 6)")
    private double returnNormWithCargo;
    @Column(columnDefinition = "numeric(8, 6)")
    private double returnNormTrailerWithCargo;
    @OneToMany(mappedBy = "type",fetch = FetchType.LAZY)
    @JsonIgnore
    private List<Truck> trucks = List.of();



    @Builder(builderMethodName = "truckTypeBuilder")
    public TruckType(Long id, boolean deleted, LocalDateTime createdDate, LocalDateTime updatedDate, String name,
                     double shippingNormWithoutCargo, double shippingNormWithCargo, double shippingNormTrailer,
                     double returnNormWithoutCargo, double returnNormWithCargo, double returnNormTrailerWithCargo) {
        super(id, deleted, createdDate, updatedDate);
        this.name = name;
        this.shippingNormWithoutCargo = shippingNormWithoutCargo;
        this.shippingNormWithCargo = shippingNormWithCargo;
        this.shippingNormTrailer = shippingNormTrailer;
        this.returnNormWithoutCargo = returnNormWithoutCargo;
        this.returnNormWithCargo = returnNormWithCargo;
        this.returnNormTrailerWithCargo = returnNormTrailerWithCargo;
    }

    public void apply(TruckType other) {
        setName(other.getName());
        setShippingNormWithoutCargo(other.getShippingNormWithoutCargo());
        setShippingNormWithCargo(other.getShippingNormWithCargo());
        setShippingNormTrailer(other.getReturnNormTrailerWithCargo());
        setReturnNormWithoutCargo(other.getReturnNormWithoutCargo());
        setReturnNormWithCargo(other.getReturnNormWithCargo());
        setReturnNormTrailerWithCargo(other.getReturnNormTrailerWithCargo());
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        TruckType truckType = (TruckType) o;
        return Double.compare(truckType.shippingNormWithoutCargo, shippingNormWithoutCargo) == 0 && Double.compare(truckType.shippingNormWithCargo, shippingNormWithCargo) == 0 && Double.compare(truckType.shippingNormTrailer, shippingNormTrailer) == 0 && Double.compare(truckType.returnNormWithoutCargo, returnNormWithoutCargo) == 0 && Double.compare(truckType.returnNormWithCargo, returnNormWithCargo) == 0 && Double.compare(truckType.returnNormTrailerWithCargo, returnNormTrailerWithCargo) == 0 && name.equals(truckType.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), name);
    }
}
