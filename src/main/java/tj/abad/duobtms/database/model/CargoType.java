package tj.abad.duobtms.database.model;

import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.Where;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@Entity
@Table(name = "cargos_types")
@SQLDelete(sql = "UPDATE cargos_types SET deleted = true WHERE id=?")
@Where(clause = "deleted = false")
public class CargoType extends AbstractEntity {
    @Column(unique = true)
    private String name;
    private Boolean manualPrice;
    private Boolean negotiatedPrice;
    private Boolean calculationRateWeight;
    private Boolean discount;

    @Builder(builderMethodName = "cargoTypeBuilder")
    public CargoType(Long id, boolean deleted, LocalDateTime createdDate, LocalDateTime updatedDate,
                     String name, Boolean manualPrice, Boolean negotiatedPrice, Boolean calculationRateWeight, Boolean discount) {
        super(id, deleted, createdDate, updatedDate);
        this.name = name;
        this.manualPrice = manualPrice;
        this.negotiatedPrice = negotiatedPrice;
        this.calculationRateWeight = calculationRateWeight;
        this.discount = discount;
    }
}
