package tj.abad.duobtms.database.model;

import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.Where;

import javax.persistence.*;
import java.time.LocalDateTime;
import java.util.Objects;

@Setter
@Getter
@NoArgsConstructor
@Entity
@Table(name = "customs_codes")
@SQLDelete(sql = "UPDATE customs_codes SET deleted = true WHERE id=?")
@Where(clause = "deleted = false")
public class CustomCode extends AbstractEntity {

    String code;
    @Column(columnDefinition = "numeric(10,2)")
    double price;
    @Column(columnDefinition = "numeric(10,2)")
    double baseRate;
    @Column(columnDefinition = "numeric(10,2)")
    double vat;
    @Column(columnDefinition = "numeric(10,2)")
    double totalPrice;
    @Column(columnDefinition = "TEXT")
    String description;
    @Enumerated(EnumType.STRING)
    Unit unit;
    @ColumnDefault("false")
    private Boolean defaultValue;
    double kgPerPlace;

    @ManyToOne
    @JoinColumn(name = "product_id")
    Product product;

    @Builder(builderMethodName = "customCodeBuilder")
    public CustomCode(Long id, boolean deleted, LocalDateTime createdDate, LocalDateTime updatedDate, String code,
                      double price, double baseRate, double vat, double totalPrice, String description, Unit unit,
                      Product product, boolean defaultValue, double kgPerPlace) {
        super(id, deleted, createdDate, updatedDate);
        this.code = code;
        this.price = price;
        this.baseRate = baseRate;
        this.vat = vat;
        this.totalPrice = totalPrice;
        this.description = description;
        this.unit = unit;
        this.product = product;
        this.defaultValue = defaultValue;
        this.kgPerPlace = kgPerPlace;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        CustomCode that = (CustomCode) o;
        return code.equals(that.code);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), code);
    }

    @Override
    public String toString() {
        return "CustomCode{" +
                "code='" + code + '\'' +
                '}';
    }
}
