package tj.abad.duobtms.database.model;

import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.Where;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import java.time.LocalDateTime;
import java.util.Set;

@Data
@NoArgsConstructor
@Entity
@Table(name = "products")
@SQLDelete(sql = "UPDATE products SET deleted = true WHERE id=?")
@Where(clause = "deleted = false")
public class Product extends AbstractEntity {
    String name;

    @OneToMany(mappedBy = "product", fetch = FetchType.LAZY)
    Set<CustomCode> customCodes = Set.of();

    @Builder(builderMethodName = "productBuilder")
    public Product(Long id, boolean deleted, LocalDateTime createdDate, LocalDateTime updatedDate, String name, Set<CustomCode> customCodes) {
        super(id, deleted, createdDate, updatedDate);
        this.name = name;
        this.customCodes = customCodes;
    }
}
