package tj.abad.duobtms.database.model;

import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Getter
@Setter
@Entity
@NoArgsConstructor
@Table(name = "exchange_transactions")
public class ExchangeTransaction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDateTime createdDate;

    @Enumerated(EnumType.STRING)
    private MoneyUnit actualMoneyUnit;

    @Column(columnDefinition = "numeric(10,2)")
    private BigDecimal actualAmount;

    @Column(columnDefinition = "numeric(6,3)")
    private BigDecimal currency;

    @Enumerated(EnumType.STRING)
    private MoneyUnit convertMoneyUnit;

    @Column(columnDefinition = "numeric(10,2)")
    private BigDecimal convertAmount;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "created_by")
    private Employee createdBy;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "warehouse_id")
    private Warehouse warehouse;

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true, mappedBy = "exchangeTransaction")
    private List<MoneyTransaction> moneyTransactions = new ArrayList<>();

    private String description;

    @Builder(builderMethodName = "exchangeTransactionBuilder")
    public ExchangeTransaction(Long id, LocalDateTime createdDate, MoneyUnit actualMoneyUnit, BigDecimal actualAmount,
                               BigDecimal currency, MoneyUnit convertMoneyUnit, BigDecimal convertAmount,
                               Employee createdBy, Warehouse warehouse, String description) {
        this.id = id;
        this.createdDate = createdDate;
        this.actualMoneyUnit = actualMoneyUnit;
        this.actualAmount = actualAmount;
        this.currency = currency;
        this.convertMoneyUnit = convertMoneyUnit;
        this.convertAmount = convertAmount;
        this.createdBy = createdBy;
        this.warehouse = warehouse;
        this.description = description;
    }

    public void addMoneyTransaction(MoneyTransaction transaction) {
        this.moneyTransactions.add(transaction);
        transaction.setExchangeTransaction(this);
    }

    public void removeMoneyTransaction(MoneyTransaction transaction) {
        this.moneyTransactions.remove(transaction);
        transaction.setExchangeTransaction(null);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ExchangeTransaction that = (ExchangeTransaction) o;
        return Objects.equals(id, that.id) && Objects.equals(createdDate, that.createdDate);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, createdDate);
    }

    @Override
    public String toString() {
        return "ExchangeTransaction{" +
                "id=" + id +
                ", createdDate=" + createdDate +
                ", actualMoneyUnit=" + actualMoneyUnit +
                ", actualAmount=" + actualAmount +
                ", currency=" + currency +
                ", convertMoneyUnit=" + convertMoneyUnit +
                ", convertAmount=" + convertAmount +
                ", createdBy=" + createdBy +
                '}';
    }
}
