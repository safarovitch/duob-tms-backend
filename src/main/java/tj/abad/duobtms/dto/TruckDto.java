package tj.abad.duobtms.dto;

import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
public class TruckDto extends AbstractDto {
    private String model;
    private Long typeId;
    private Long trailerId;
    private Long driverId;
    private String number;
    private Double tankCapacity;
    private Double liftingCapacity;
    private Double totalBodyCapacity;
    private BigDecimal residueOfTank;
    private Double weight;

    @Builder(builderMethodName = "truckBuilder")
    public TruckDto(Long id, LocalDateTime createdDate, LocalDateTime updatedDate, String model, Long typeId,
                    Long trailerId, Long driverId, String number, Double tankCapacity, Double liftingCapacity,
                    Double totalBodyCapacity, BigDecimal residueOfTank,Double weight) {
        super(id, createdDate, updatedDate);
        this.model = model;
        this.typeId = typeId;
        this.trailerId = trailerId;
        this.driverId = driverId;
        this.number = number;
        this.tankCapacity = tankCapacity;
        this.liftingCapacity = liftingCapacity;
        this.totalBodyCapacity = totalBodyCapacity;
        this.residueOfTank = residueOfTank;
        this.weight = weight;
    }
}
