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
@Table(name = "warehouses")
@SQLDelete(sql = "UPDATE warehouses SET deleted = true WHERE id=?")
@Where(clause = "deleted = false")
public class Warehouse extends AbstractEntity {
    @Column(unique = true)
    private String name;

    @Builder(builderMethodName = "warehouseBuilder")
    public Warehouse(Long id, boolean deleted, LocalDateTime createdDate, LocalDateTime updatedDate,
                     String name, String address) {
        super(id, deleted, createdDate, updatedDate);
        this.name = name;
    }

    public void apply(Warehouse newWarehouse) {
        setId(newWarehouse.getId());
        setName(newWarehouse.getName());
    }
}
