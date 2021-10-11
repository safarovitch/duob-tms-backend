package tj.abad.duobtms.database.model;

import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.Fetch;
import org.hibernate.annotations.FetchMode;

import javax.persistence.*;
import java.time.LocalDateTime;

@Setter
@Getter
@NoArgsConstructor
@Entity
@Table(name = "money_on_roads")
public class MoneyOnRoad extends AbstractEntity {
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "application_id")
    private Application application;
    @Fetch(FetchMode.JOIN)
    @OneToOne(fetch = FetchType.LAZY, mappedBy = "moneyOnRoad")
    private MoneyTransaction moneyTransaction;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "created_by")
    private Employee createdBy;
    private boolean delivered = false;

    @Builder(builderMethodName = "moneyOnRoadBuilder")
    public MoneyOnRoad(Long id, boolean deleted, LocalDateTime createdDate, LocalDateTime updatedDate, Application application,
                       MoneyTransaction moneyTransaction, Employee createdBy, boolean delivered) {
        super(id, deleted, createdDate, updatedDate);
        this.application = application;
        this.moneyTransaction = moneyTransaction;
        this.createdBy = createdBy;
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
