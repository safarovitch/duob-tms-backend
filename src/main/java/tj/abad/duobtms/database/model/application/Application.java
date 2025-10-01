package tj.abad.duobtms.database.model.application;

import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.Where;
import tj.abad.duobtms.database.model.*;

import javax.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "applications")
@SQLDelete(sql = "UPDATE users SET deleted = true WHERE id=?")
@Where(clause = "deleted = false")
@Inheritance(strategy = InheritanceType.JOINED)
public class Application extends AbstractEntity {
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "created_by")
    private Employee createdBy;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "in_warehouse")
    private Warehouse inWarehouse;

    @Enumerated(EnumType.STRING)
    private MoneyUnit actualMoneyUnit;

    @Column(columnDefinition = "numeric(10,2)")
    private BigDecimal actualAmount;

    @Column(columnDefinition = "numeric(10,2)")
    private BigDecimal totalAmount;

    @Enumerated(EnumType.STRING)
    private MoneyUnit convertMoneyUnit;

    @Column(columnDefinition = "numeric(6,3)")
    private BigDecimal currency;

    @Column(columnDefinition = "numeric(10,2)")
    private BigDecimal convertAmount;

    @Enumerated(EnumType.STRING)
    private ApplicationStatus status;

    private boolean adminApproval = false;

    private String description;

    private String images;

    @OneToMany(mappedBy = "application", fetch = FetchType.LAZY)
    private List<MoneyTransaction> moneyTransactions;

    @Builder(builderMethodName = "applicationBuilder")
    public Application(Long id, boolean deleted, LocalDateTime createdDate, LocalDateTime updatedDate, Employee createdBy,
                       Warehouse inWarehouse, MoneyUnit actualMoneyUnit, BigDecimal actualAmount, BigDecimal totalAmount,
                       MoneyUnit convertMoneyUnit, BigDecimal currency, BigDecimal convertAmount, ApplicationStatus status,
                       boolean adminApproval, String description, String images) {
        super(id, deleted, createdDate, updatedDate);
        this.createdBy = createdBy;
        this.inWarehouse = inWarehouse;
        this.actualMoneyUnit = actualMoneyUnit;
        this.actualAmount = actualAmount;
        this.totalAmount = totalAmount;
        this.convertMoneyUnit = convertMoneyUnit;
        this.currency = currency;
        this.convertAmount = convertAmount;
        this.status = status;
        this.adminApproval = adminApproval;
        this.description = description;
        this.images = images;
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
