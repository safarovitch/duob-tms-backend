package tj.abad.duobtms.database.model;

import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.Where;
import tj.abad.duobtms.dto.EmployeeDto;
import tj.abad.duobtms.dto.WarehouseDto;

import javax.persistence.Column;
import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@Entity
@Table(name = "warehouses")
@SQLDelete(sql = "UPDATE warehouses SET deleted = true WHERE id=?")
@Where(clause = "deleted = false")
public class Warehouse extends AbstractEntity {
    @Column(unique = true)
    private String name;
    @OneToMany(mappedBy = "warehouse")
    private List<Employee> employees = new ArrayList<>();

    @Builder(builderMethodName = "warehouseBuilder")
    public Warehouse(Long id, boolean deleted, LocalDateTime createdDate, LocalDateTime updatedDate,
                     String name, List<Employee> employees) {
        super(id, deleted, createdDate, updatedDate);
        this.name = name;
        this.employees = employees;

    }

    public void apply(Warehouse newWarehouse) {
        setId(newWarehouse.getId());
        setName(newWarehouse.getName());
        setEmployees(newWarehouse.getEmployees());
    }
}
