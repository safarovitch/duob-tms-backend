package tj.abad.duobtms.response;

import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import tj.abad.duobtms.dto.AbstractDto;
import tj.abad.duobtms.dto.DriverOptionDto;
import tj.abad.duobtms.dto.TrailerOptionDto;
import tj.abad.duobtms.dto.TruckTypeOptionDto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
public class TruckResponse extends AbstractDto {
    private String model;
    private TruckTypeOptionDto type;
    private TrailerOptionDto trailer;
    private DriverOptionDto driver;
    private String number;
    private Double tankCapacity;
    private Double liftingCapacity;
    private Double totalBodyCapacity;
    private BigDecimal residueOfTank;
    private Double weight;

    @Builder(builderMethodName = "truckResponseBuilder")
    public TruckResponse(Long id, LocalDateTime createdDate, LocalDateTime updatedDate, String model,
                         TruckTypeOptionDto type, TrailerOptionDto trailer, DriverOptionDto driver, String number,
                         Double tankCapacity, Double liftingCapacity, Double totalBodyCapacity, BigDecimal residueOfTank, Double weight) {
        super(id, createdDate, updatedDate);
        this.model = model;
        this.type = type;
        this.trailer = trailer;
        this.driver = driver;
        this.number = number;
        this.tankCapacity = tankCapacity;
        this.liftingCapacity = liftingCapacity;
        this.totalBodyCapacity = totalBodyCapacity;
        this.residueOfTank = residueOfTank;
        this.weight = weight;
    }
}

