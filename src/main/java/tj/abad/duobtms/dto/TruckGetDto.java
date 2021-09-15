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

    private String type;
    private Double tankCapacity;
    private Double liftingCapacity;
    private String number;
    private Double totalBodyCapacity;
    private double residueOfTank;

    @Builder(builderMethodName = "truckBuilder")
    public TruckGetDto(Long id, LocalDateTime createdDate, LocalDateTime updatedDate, String type, Double tankCapacity,
                       Double liftingCapacity, String number, Double totalBodyCapacity, double residueOfTank) {
        super(id, createdDate, updatedDate);
        this.type = type;
        this.tankCapacity = tankCapacity;
        this.liftingCapacity = liftingCapacity;
        this.number = number;
        this.totalBodyCapacity = totalBodyCapacity;
        this.residueOfTank = residueOfTank;
    }
}
