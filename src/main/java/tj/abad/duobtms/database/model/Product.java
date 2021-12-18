package tj.abad.duobtms.database.model;

import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.ColumnDefault;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.Where;

import javax.persistence.*;
import java.time.LocalDateTime;
import java.util.Set;

@Data
@NoArgsConstructor
@Entity
@Table(name = "products")
@SQLDelete(sql = "UPDATE products SET deleted = true WHERE id=?")
@Where(clause = "deleted = false")
public class Product extends AbstractEntity {
    @Column(unique = true)
    private String name;
    @ColumnDefault("false")
    private boolean defaultValue;

    @OneToMany(mappedBy = "product", fetch = FetchType.LAZY)
    Set<CustomCode> customCodes = Set.of();

    @Builder(builderMethodName = "productBuilder")
    public Product(Long id, boolean deleted, LocalDateTime createdDate, LocalDateTime updatedDate, String name, boolean defaultValue, Set<CustomCode> customCodes) {
        super(id, deleted, createdDate, updatedDate);
        this.name = name;
        this.defaultValue = defaultValue;
        this.customCodes = customCodes;
    }
}
