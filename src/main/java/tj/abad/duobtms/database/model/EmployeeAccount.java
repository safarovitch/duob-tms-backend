package tj.abad.duobtms.database.model;

import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.Where;

import javax.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Setter
@Getter
@NoArgsConstructor
@Entity
@Table(name = "employee_accounts")
@SQLDelete(sql = "UPDATE employee_accounts SET deleted = true WHERE id=?")
@Where(clause = "deleted = false")
public class EmployeeAccount extends AbstractEntity {
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "employee_id")
    private Employee employee;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "created_by")
    private Employee createdBy;
    @Enumerated(EnumType.STRING)
    private EmployeeAccountType type;
    @Enumerated(EnumType.STRING)
    private MoneyUnit actualMoneyUnit;
    @Column(columnDefinition = "numeric(12, 2) default 0.00")
    private BigDecimal actualAmount;
    @Enumerated(EnumType.STRING)
    private MoneyUnit convertMoneyUnit;
    @Column(columnDefinition = "numeric(12, 2) default 0.00")
    private BigDecimal convertAmount;
    private BigDecimal currency;
    private BigDecimal totalAmount;
    private String description;
    private boolean cashierConfirmation = Boolean.FALSE;
    private boolean adminConfirmation = Boolean.FALSE;
    private String imagePath;

    @Builder(builderMethodName = "employeeAccountBuilder")
    public EmployeeAccount(Long id, boolean deleted, LocalDateTime createdDate, LocalDateTime updatedDate,
                           Employee employee, Employee createdBy, EmployeeAccountType type, MoneyUnit actualMoneyUnit,
                           BigDecimal actualAmount, MoneyUnit convertMoneyUnit, BigDecimal convertAmount,
                           BigDecimal currency, BigDecimal totalAmount, String description,
                           boolean cashierConfirmation, boolean adminConfirmation, String imagePath) {
        super(id, deleted, createdDate, updatedDate);
        this.employee = employee;
        this.createdBy = createdBy;
        this.type = type;
        this.actualMoneyUnit = actualMoneyUnit;
        this.actualAmount = actualAmount;
        this.convertMoneyUnit = convertMoneyUnit;
        this.convertAmount = convertAmount;
        this.currency = currency;
        this.totalAmount = totalAmount;
        this.description = description;
        this.cashierConfirmation = cashierConfirmation;
        this.adminConfirmation = adminConfirmation;
        this.imagePath = imagePath;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        return super.equals(o);
    }

    @Override
    public int hashCode() {
        return super.hashCode();
    }
}
