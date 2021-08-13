package tj.abad.duobtms.database.model;

import lombok.*;
import org.hibernate.annotations.*;

import javax.persistence.Entity;
import javax.persistence.Table;
@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "warehouses")
@SQLDelete(sql = "UPDATE warehouses SET deleted = true WHERE id=?")
@FilterDef(name = "deletedWarehouseFilter", parameters = @ParamDef(name = "isDeleted", type = "boolean"))
@Filter(name = "deletedWarehouseFilter", condition = "deleted= :isDeleted")
@Where(clause = "deleted = false")
public class Warehouse extends AbstractEntity {
    private String name;
    private String address;
    public void apply(Warehouse newWarehouse) {
        setId(newWarehouse.getId());
        setName(newWarehouse.getName());
        setAddress(newWarehouse.getAddress());
    }
}
