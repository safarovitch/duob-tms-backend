package tj.abad.duobtms.database.model;

import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.Where;
import tj.abad.duobtms.dto.TruckDto;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@Entity
@Table(name = "trucks")
@SQLDelete(sql = "UPDATE drivers SET deleted = true WHERE id=?")
@Where(clause = "deleted = false")
public class Truck extends AbstractEntity{

    private String truckType;
    private Double tankCapacity;
    private Double liftingCapacity;
    private String truckNumber;
    private Double totalBodyCapacity;
    private Double residueOfTank = 0.0;

    @Builder(builderMethodName = "truckBuilder")
    public Truck(Long id, boolean deleted, LocalDateTime createdDate, LocalDateTime updatedDate, String truckType, Double tankCapacity, Double liftingCapacity, String truckNumber, Double totalBodyCapacity, Double residueOfTank) {
        super(id, deleted, createdDate, updatedDate);
        this.truckType = truckType;
        this.tankCapacity = tankCapacity;
        this.liftingCapacity = liftingCapacity;
        this.truckNumber = truckNumber;
        this.totalBodyCapacity = totalBodyCapacity;
        this.residueOfTank = residueOfTank;
    }

    public void apply(TruckDto truck) {
        setTruckType(truck.getTruckType());
        setTankCapacity(truck.getTankCapacity());
        setLiftingCapacity(truck.getLiftingCapacity());
        setTruckNumber(truck.getTruckNumber());
        setTotalBodyCapacity(truck.getTotalBodyCapacity());
    }
}
