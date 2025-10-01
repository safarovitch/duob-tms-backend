package tj.abad.duobtms.database.model.application;

import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import tj.abad.duobtms.database.model.Client;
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
@Table(name = "application_client_balances")
public class ApplicationClientBalance extends Application {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "client_id")
    private Client client;

    @Enumerated(EnumType.STRING)
    private ApplicationType type;

    @Builder(builderMethodName = "applicationClientBalanceBuilder")
    public ApplicationClientBalance(Long id, boolean deleted, LocalDateTime createdDate, LocalDateTime updatedDate,
                                    Employee createdBy, Warehouse inWarehouse, MoneyUnit actualMoneyUnit,
                                    BigDecimal actualAmount, BigDecimal totalAmount, MoneyUnit convertMoneyUnit,
                                    BigDecimal currency, BigDecimal convertAmount, ApplicationStatus status, boolean adminApproval,
                                    String description, String images, Client client, ApplicationType type) {
        super(id, deleted, createdDate, updatedDate, createdBy, inWarehouse, actualMoneyUnit, actualAmount, totalAmount,
                convertMoneyUnit, currency, convertAmount, status, adminApproval, description, images);
        this.client = client;
        this.type = type;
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
