package tj.abad.duobtms.database.model;

import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.Where;

import javax.persistence.*;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@Entity
@Table(name = "customs_codes")
@SQLDelete(sql = "UPDATE customs_codes SET deleted = true WHERE id=?")
@Where(clause = "deleted = false")
public class CustomCode extends AbstractEntity {
    private String code;
    private double price;
    private double baseRate;
    private double vat;
    private double totalRate;
    @Column(columnDefinition = "TEXT")
    private String description;
    @Enumerated(EnumType.STRING)
    private Unit unit;

    @ManyToOne
    @JoinColumn(name = "product_id")
    private Product product;

    @Builder(builderMethodName = "customCodeBuilder")
    public CustomCode(Long id, boolean deleted, LocalDateTime createdDate, LocalDateTime updatedDate, String code, double price,
                      double baseRate, double vat, double totalRate, String description, Unit unit, Product product) {
        super(id, deleted, createdDate, updatedDate);
        this.code = code;
        this.price = price;
        this.baseRate = baseRate;
        this.vat = vat;
        this.totalRate = totalRate;
        this.description = description;
        this.unit = unit;
        this.product = product;
    }
}
