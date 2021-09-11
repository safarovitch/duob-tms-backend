package tj.abad.duobtms.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TruckDto extends AbstractDto{

    private String truckType;
    private Double tankCapacity;
    private Double liftingCapacity;
    private String truckNumber;
    private Double totalBodyCapacity;

    @Builder(builderMethodName = "truckBuilder")
    public TruckDto(Long id, LocalDateTime createdDate, LocalDateTime updatedDate, String truckType, Double tankCapacity, Double liftingCapacity, String truckNumber, Double totalBodyCapacity, Double residueOfTank) {
        super(id, createdDate, updatedDate);
        this.truckType = truckType;
        this.tankCapacity = tankCapacity;
        this.liftingCapacity = liftingCapacity;
        this.truckNumber = truckNumber;
        this.totalBodyCapacity = totalBodyCapacity;
    }
}
