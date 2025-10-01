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
@Table(name = "fuels")
@SQLDelete(sql = "UPDATE fuels SET deleted = true WHERE id=?")
@Where(clause = "deleted = false")
public class Fuel extends AbstractEntity {
    String refuelingDate;
    @Column(columnDefinition = "numeric(10,2)")
    Double liter;
    @Column(columnDefinition = "numeric(10,2)")
    Double price;
    @Column(columnDefinition = "numeric(10,2)")
    Double totalPrice;
    @Enumerated(EnumType.STRING)
    MoneyUnit unit;
    String description;
    @Enumerated(EnumType.STRING)
    RefuelingType type;

    @ManyToOne
    @JoinColumn(name = "road_id")
    Road road;

    @Builder(builderMethodName = "fuelBuilder")
    public Fuel(Long id, boolean deleted, LocalDateTime createdDate, LocalDateTime updatedDate, String refuelingDate, Double liter, Double price, Double totalPrice,
                MoneyUnit unit, String description, RefuelingType type, Road road) {
        super(id, deleted, createdDate, updatedDate);
        this.refuelingDate = refuelingDate;
        this.liter = liter;
        this.price = price;
        this.totalPrice = totalPrice;
        this.unit = unit;
        this.description = description;
        this.type = type;
        this.road = road;
    }
}
