package tj.abad.duobtms.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TruckDto extends AbstractDto {

    private Long typeId;
    private Double tankCapacity;
    private Double liftingCapacity;
    private String number;
    private Double totalBodyCapacity;

    @Builder(builderMethodName = "truckBuilder")
    public TruckDto(Long id, LocalDateTime createdDate, LocalDateTime updatedDate, Long typeId, Double tankCapacity, Double liftingCapacity, String number, Double totalBodyCapacity) {
        super(id, createdDate, updatedDate);
        this.typeId = typeId;
        this.tankCapacity = tankCapacity;
        this.liftingCapacity = liftingCapacity;
        this.number = number;
        this.totalBodyCapacity = totalBodyCapacity;
    }
}
