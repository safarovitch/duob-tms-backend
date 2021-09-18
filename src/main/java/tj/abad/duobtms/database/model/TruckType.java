package tj.abad.duobtms.database.model;


import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.Where;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@Entity
@Table(name = "truck_types")
@SQLDelete(sql = "UPDATE truck_types SET deleted = true WHERE id=?")
@Where(clause = "deleted = false")
public class TruckType extends AbstractEntity {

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
    @OneToMany(mappedBy = "type")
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
}
