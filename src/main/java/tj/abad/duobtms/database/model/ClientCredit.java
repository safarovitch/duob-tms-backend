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
@Table(name = "client_credits")
@SQLDelete(sql = "UPDATE client_credits SET deleted = true WHERE id=?")
@Where(clause = "deleted = false")
public class ClientCredit extends AbstractEntity {
    @Column(columnDefinition = "numeric(10,2)")
    BigDecimal amount;
    @Column(columnDefinition = "numeric(10,2)")
    BigDecimal balance;
    @Column(columnDefinition = "TEXT")
    String description;
    @Enumerated(EnumType.STRING)
    CreditType type;
    boolean adminApproval;
    boolean cashierApproval;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "client_id")
    private Client client;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "created_by")
    private Employee createdBy;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "warehouse_id")
    private Warehouse warehouse;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "parent_id")
    private ClientCredit parent;

    @Builder(builderMethodName = "clientCreditBuilder")
    public ClientCredit(Long id, boolean deleted, LocalDateTime createdDate, LocalDateTime updatedDate, BigDecimal amount, BigDecimal balance,
                        String description, CreditType type, boolean adminApproval, boolean cashierApproval, Client client, Employee createdBy, Warehouse warehouse, ClientCredit parent) {
        super(id, deleted, createdDate, updatedDate);
        this.amount = amount;
        this.balance = balance;
        this.description = description;
        this.type = type;
        this.adminApproval = adminApproval;
        this.cashierApproval = cashierApproval;
        this.client = client;
        this.createdBy = createdBy;
        this.warehouse = warehouse;
        this.parent = parent;
    }
}
