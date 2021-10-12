package tj.abad.duobtms.database.model;

import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.Fetch;
import org.hibernate.annotations.FetchMode;

import javax.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Objects;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "applications")
public class Application extends AbstractEntity {
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "in_warehouse")
    private Warehouse inWarehouse;
    @Fetch(FetchMode.JOIN)
    @OneToOne(fetch = FetchType.LAZY, mappedBy = "application")
    private MoneyTransaction moneyTransaction;
    @Fetch(FetchMode.JOIN)
    @OneToOne(cascade = CascadeType.ALL,fetch = FetchType.LAZY, mappedBy = "application")
    private MoneyOnRoad moneyOnRoad;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "created_by")
    private Employee createdBy;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "employee_id")
    private Employee employee;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "client_id")
    private Client client;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "article_id")
    private Article article;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "to_warehouse")
    private Warehouse toWarehouse;
    @Column(columnDefinition = "numeric(10,2)")
    private BigDecimal amount;
    @Enumerated(EnumType.STRING)
    private MoneyUnit moneyUnit;
    @Column(columnDefinition = "numeric(6,3)")
    private BigDecimal currency;
    @Column(columnDefinition = "numeric(10,2)")
    private BigDecimal totalUSD;
    private String images;
    @Enumerated(EnumType.STRING)
    private ApplicationType applicationType;
    @Enumerated(EnumType.STRING)
    private Status status;
    private boolean adminApproval = false;
    private String description;

    @Builder(builderMethodName = "incomeApplicationBuilder")
    public Application(Long id, boolean deleted, LocalDateTime createdDate, LocalDateTime updatedDate, Warehouse inWarehouse,
                       MoneyTransaction moneyTransaction, MoneyOnRoad moneyOnRoad, Employee createdBy, Employee employee, Client client,
                       Article article,Warehouse toWarehouse, BigDecimal amount, MoneyUnit moneyUnit, BigDecimal currency,
                       BigDecimal totalUSD, String images, ApplicationType applicationType,
                       Status status, boolean adminApproval, String description) {
        super(id, deleted, createdDate, updatedDate);
        this.inWarehouse = inWarehouse;
        this.moneyTransaction = moneyTransaction;
        this.moneyOnRoad = moneyOnRoad;
        this.createdBy = createdBy;
        this.employee = employee;
        this.client = client;
        this.article = article;
        this.toWarehouse = toWarehouse;
        this.amount = amount;
        this.moneyUnit = moneyUnit;
        this.currency = currency;
        this.totalUSD = totalUSD;
        this.images = images;
        this.applicationType = applicationType;
        this.status = status;
        this.adminApproval = adminApproval;
        this.description = description;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        Application that = (Application) o;
        return Objects.equals(description, that.description);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), description);
    }
}
