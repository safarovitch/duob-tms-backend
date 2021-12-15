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
import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@Entity
@Table(name = "cargos_types")
@SQLDelete(sql = "UPDATE cargos_types SET deleted = true WHERE id=?")
@Where(clause = "deleted = false")
public class CargoType extends AbstractEntity {
    @Column(unique = true)
    private String name;
    private boolean manualPrice = false;
    private boolean negotiatedPrice = false;
    private boolean calculationRateWeight = false;
    private boolean discount = false;
    @ColumnDefault("false")
    private boolean defaultValue;

    @Builder(builderMethodName = "cargoTypeBuilder")
    public CargoType(Long id, boolean deleted, LocalDateTime createdDate, LocalDateTime updatedDate, String name,
                     boolean manualPrice, boolean negotiatedPrice, boolean calculationRateWeight, boolean discount) {
                     boolean manualPrice, boolean negotiatedPrice, boolean calculationRateWeight, boolean discount,
                     boolean defaultValue) {
        super(id, deleted, createdDate, updatedDate);
        this.name = name;
        this.manualPrice = manualPrice;
        this.negotiatedPrice = negotiatedPrice;
        this.calculationRateWeight = calculationRateWeight;
        this.discount = discount;
        this.defaultValue = defaultValue;
    }
}
