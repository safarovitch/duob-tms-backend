package tj.abad.duobtms.database.model;

import lombok.*;
import org.hibernate.annotations.ColumnDefault;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.Where;

import javax.persistence.*;
import java.time.LocalDateTime;
import java.util.Objects;
import java.util.Set;
@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "products")
@SQLDelete(sql = "UPDATE products SET deleted = true WHERE id=?")
@Where(clause = "deleted = false")
public class Product extends AbstractEntity {
    private String name;
    @ColumnDefault("false")
    private Boolean defaultValue;

    @OneToMany(mappedBy = "product", fetch = FetchType.LAZY)
    Set<CustomCode> customCodes = Set.of();

    @Builder(builderMethodName = "productBuilder")
    public Product(Long id, boolean deleted, LocalDateTime createdDate, LocalDateTime updatedDate, String name, boolean defaultValue, Set<CustomCode> customCodes) {
        super(id, deleted, createdDate, updatedDate);
        this.name = name;
        this.defaultValue = defaultValue;
        this.customCodes = customCodes;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        Product product = (Product) o;
        return Objects.equals(name, product.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), name);
    }
}
