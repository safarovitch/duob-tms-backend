package tj.abad.duobtms.database.model;

import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Setter
@Getter
@NoArgsConstructor
@Entity
@Table(name = "money_transaction")
public class MoneyTransaction extends AbstractEntity {
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "application_id")
    private Application application;
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "money_on_road_id")
    private MoneyOnRoad moneyOnRoad;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "warehouse_id")
    private Warehouse warehouse;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "created_by")
    private Employee createdBy;
    @Enumerated(EnumType.STRING)
    private TransactionType type;
    private BigDecimal amount;
    private BigDecimal currencyUSD;
    @Enumerated(EnumType.STRING)
    private MoneyUnit moneyUnit;

    @Builder(builderMethodName = "moneyTransactionBuilder")
    public MoneyTransaction(Long id, boolean deleted, LocalDateTime createdDate, LocalDateTime updatedDate,
                            Application application,MoneyOnRoad moneyOnRoad, Warehouse warehouse, Employee createdBy,
                            TransactionType type, BigDecimal amount, BigDecimal currencyUSD, MoneyUnit moneyUnit) {
        super(id, deleted, createdDate, updatedDate);
        this.application = application;
        this.moneyOnRoad = moneyOnRoad;
        this.warehouse = warehouse;
        this.createdBy = createdBy;
        this.type = type;
        this.amount = amount;
        this.currencyUSD = currencyUSD;
        this.moneyUnit = moneyUnit;
    }
}
