package tj.abad.duobtms.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotEmpty;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
public class TruckDto extends AbstractDto {

    private Long typeId;
    private String type;
    private Double tankCapacity;
    private Double liftingCapacity;
    @NotEmpty
    private String number;
    private Double totalBodyCapacity;
    private double residueOfTank;

    @Builder(builderMethodName = "truckBuilder")
    public TruckDto(Long id, LocalDateTime createdDate, LocalDateTime updatedDate, Long typeId, String type,
                    Double tankCapacity, Double liftingCapacity, String number, Double totalBodyCapacity,
                    double residueOfTank) {
        super(id, createdDate, updatedDate);
        this.typeId = typeId;
        this.type = type;
        this.tankCapacity = tankCapacity;
        this.liftingCapacity = liftingCapacity;
        this.number = number;
        this.totalBodyCapacity = totalBodyCapacity;
        this.residueOfTank = residueOfTank;
    }
}
