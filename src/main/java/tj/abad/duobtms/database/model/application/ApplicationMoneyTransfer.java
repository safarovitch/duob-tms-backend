package tj.abad.duobtms.database.model.application;

import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import tj.abad.duobtms.database.model.Employee;
import tj.abad.duobtms.database.model.MoneyUnit;
import tj.abad.duobtms.database.model.Warehouse;

import javax.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "application_money_transfers")
public class ApplicationMoneyTransfer extends Application {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "transfer_by")
    private Employee transferBy;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "to_warehouse")
    private Warehouse toWarehouse;

    @Column(columnDefinition = "numeric(10,2)")
    private BigDecimal amountOnRoad;

    @Enumerated(EnumType.STRING)
    private MoneyUnit onRoadMoneyUnit;

    private boolean delivered;

    @Builder(builderMethodName = "applicationMoneyTransferBuilder")
    public ApplicationMoneyTransfer(Long id, boolean deleted, LocalDateTime createdDate, LocalDateTime updatedDate,
                                    Employee createdBy, Warehouse inWarehouse, MoneyUnit actualMoneyUnit, BigDecimal actualAmount,
                                    BigDecimal totalAmount, MoneyUnit convertMoneyUnit, BigDecimal currency, BigDecimal convertAmount,
                                    ApplicationStatus status, boolean adminApproval, String description, String images,
                                    Employee transferBy, Warehouse toWarehouse, BigDecimal amountOnRoad,
                                    MoneyUnit onRoadMoneyUnit, boolean delivered) {
        super(id, deleted, createdDate, updatedDate, createdBy, inWarehouse, actualMoneyUnit, actualAmount, totalAmount,
                convertMoneyUnit, currency, convertAmount, status, adminApproval, description, images);
        this.transferBy = transferBy;
        this.toWarehouse = toWarehouse;
        this.amountOnRoad = amountOnRoad;
        this.onRoadMoneyUnit = onRoadMoneyUnit;
        this.delivered = delivered;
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
