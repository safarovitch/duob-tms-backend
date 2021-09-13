package tj.abad.duobtms.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TruckGetDto extends AbstractDto{

    private String truckType;
    private Double tankCapacity;
    private Double liftingCapacity;
    private String truckNumber;
    private Double totalBodyCapacity;
    private double residueOfTank;

    @Builder(builderMethodName = "truckBuilder")
    public TruckGetDto(Long id, LocalDateTime createdDate, LocalDateTime updatedDate, String truckType, Double tankCapacity, Double liftingCapacity, String truckNumber, Double totalBodyCapacity) {
        super(id, createdDate, updatedDate);
        this.truckType = truckType;
        this.tankCapacity = tankCapacity;
        this.liftingCapacity = liftingCapacity;
        this.truckNumber = truckNumber;
        this.totalBodyCapacity = totalBodyCapacity;
    }
}
