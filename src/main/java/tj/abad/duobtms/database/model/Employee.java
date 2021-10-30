package tj.abad.duobtms.database.model;

import lombok.*;

import javax.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

@Setter
@Getter
@NoArgsConstructor
@Entity
@Table(name = "employees")
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@ToString(of = "phoneNumber")
public class Employee extends User {
    @EqualsAndHashCode.Include
    private String phoneNumber;
    private String birthdate;
    private String address;
    private boolean accountability = Boolean.FALSE;
    @Column(columnDefinition = "numeric(12, 2) default 0.00")
    private BigDecimal balanceTJS;
    @Column(columnDefinition = "numeric(12, 2) default 0.00")
    private BigDecimal balanceUSD;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "warehouse_id")
    private Warehouse warehouse;

    @OneToMany(mappedBy = "employee", fetch = FetchType.LAZY)
    List<EmployeeAccount> employeeAccounts = new ArrayList<>();

    @OneToMany(mappedBy = "createdBy")
    private List<IncomeCargo> employeeIncomeCargos = new ArrayList<>();

    @Builder(builderMethodName = "employeeBuilder")
    public Employee(Long id, boolean deleted, LocalDateTime createdDate, LocalDateTime updatedDate, String name, String username,
                    String code, String password, String avatar, Set<Role> roles, String phoneNumber, String birthdate, String address, boolean accountability,
                    Warehouse warehouse, List<IncomeCargo> employeeIncomeCargos) {
        super(id, deleted, createdDate, updatedDate, name, username, code, password, avatar, roles);
        this.phoneNumber = phoneNumber;
        this.birthdate = birthdate;
        this.address = address;
        this.accountability = accountability;
        this.warehouse = warehouse;
        this.employeeIncomeCargos = employeeIncomeCargos;
    }
}
