package tj.abad.duobtms.database.model;

import lombok.*;

import javax.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Setter
@Getter
@NoArgsConstructor
@Entity
@Table(name = "employees")
public class Employee extends User {
    @OneToMany(mappedBy = "employee", fetch = FetchType.LAZY)
    List<EmployeeAccount> employeeAccounts = new ArrayList<>();
    @EqualsAndHashCode.Include
    private String phoneNumber;
    private String birthdate;
    private String address;
    private boolean accountability = Boolean.FALSE;
    @Column(columnDefinition = "numeric(12, 2) default '0.00'")
    private BigDecimal secondaryBalance;
    @Column(columnDefinition = "numeric(12, 2) default '0.00'")
    private BigDecimal balanceUSD;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "warehouse_id")
    private Warehouse warehouse;
    @OneToMany(mappedBy = "createdBy")
    private List<IncomeCargo> employeeIncomeCargos = new ArrayList<>();

    @Builder(builderMethodName = "employeeBuilder")
    public Employee(Long id, boolean deleted, LocalDateTime createdDate, LocalDateTime updatedDate, String name,
                    String username, String code, String password, String avatar, String phoneNumber, String birthdate,
                    String address, boolean accountability, BigDecimal secondaryBalance, BigDecimal balanceUSD, Warehouse warehouse) {
        super(id, deleted, createdDate, updatedDate, name, username, code, password, avatar);
        this.phoneNumber = phoneNumber;
        this.birthdate = birthdate;
        this.address = address;
        this.accountability = accountability;
        this.secondaryBalance = secondaryBalance;
        this.balanceUSD = balanceUSD;
        this.warehouse = warehouse;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        Employee employee = (Employee) o;
        return Objects.equals(phoneNumber, employee.phoneNumber);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), phoneNumber);
    }
}
