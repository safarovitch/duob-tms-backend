package tj.abad.duobtms.database.model;

import lombok.*;
import org.hibernate.annotations.*;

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
    private String name;
    private String address;

    public void apply(Warehouse newWarehouse) {
        setId(newWarehouse.getId());
        setName(newWarehouse.getName());
        setAddress(newWarehouse.getAddress());
    }

    @Builder(builderMethodName = "warehouseBuilder")
    public Warehouse(Long id, boolean deleted, LocalDateTime createdDate, LocalDateTime updatedDate,
                     String name, String address) {
        super(id, deleted, createdDate, updatedDate);
        this.name = name;
        this.address = address;
    }
}
