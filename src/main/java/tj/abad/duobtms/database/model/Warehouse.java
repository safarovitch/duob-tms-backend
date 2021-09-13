package tj.abad.duobtms.database.model;

import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.Where;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

//@Data
@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "warehouses")
@SQLDelete(sql = "UPDATE warehouses SET deleted = true, updated_date= now() WHERE id=?")
@Where(clause = "deleted = false")
public class Warehouse extends AbstractEntity {
    @Column(unique = true)
    private String name;

    @OneToMany(mappedBy = "warehouse")
    private List<FuelTransaction> fuelTransactions = new ArrayList<>();

    @OneToMany(mappedBy = "warehouse")
    private List<Employee> employees = new ArrayList<>();

    @OneToMany(mappedBy = "warehouse")
    private List<IncomeCargo> incomeCargos = new ArrayList<>();

    @OneToMany(mappedBy = "warehouse")
    private List<Tariff> tariffs = new ArrayList<>();

    @Builder(builderMethodName = "warehouseBuilder")
    public Warehouse(Long id, boolean deleted, LocalDateTime createdDate, LocalDateTime updatedDate,
                     String name, List<Employee> employees, List<Tariff> tariffs) {
        super(id, deleted, createdDate, updatedDate);
        this.name = name;
        this.employees = employees;
        this.tariffs = tariffs;

    }

    public void apply(Warehouse newWarehouse) {
        setId(newWarehouse.getId());
        setName(newWarehouse.getName());
        setEmployees(newWarehouse.getEmployees());
        setTariffs(newWarehouse.getTariffs());
    }
}
