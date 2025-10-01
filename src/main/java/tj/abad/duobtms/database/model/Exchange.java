package tj.abad.duobtms.database.model;

import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.Where;

import javax.persistence.*;
import java.time.LocalDateTime;

@Setter
@Getter
@NoArgsConstructor
@Entity
@Table(name = "exchanges")
@SQLDelete(sql = "UPDATE exchanges SET deleted = true WHERE id=?")
@Where(clause = "deleted = false")
public class Exchange extends AbstractEntity {
    @Enumerated(EnumType.STRING)
    MoneyUnit unit;
    @Column(columnDefinition = "numeric(10,3)")
    Double currency;

    @Builder(builderMethodName = "exchangeBuilder")
    public Exchange(Long id, boolean deleted, LocalDateTime createdDate, LocalDateTime updatedDate, MoneyUnit unit, Double currency) {
        super(id, deleted, createdDate, updatedDate);
        this.unit = unit;
        this.currency = currency;
    }
}
