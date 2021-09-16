package tj.abad.duobtms.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TrailerDto extends AbstractDto {

    private Long truckId;
    private String truckNumber;
    private String number;
    private Double liftingCapacity;
    private Double totalBodyCapacity;

    @Builder(builderMethodName = "trailerBuilder")
    public TrailerDto(Long id, LocalDateTime createdDate, LocalDateTime updatedDate, Long truckId, String truckNumber, String number, Double liftingCapacity, Double totalBodyCapacity) {
        super(id, createdDate, updatedDate);
        this.truckId = truckId;
        this.truckNumber = truckNumber;
        this.number = number;
        this.liftingCapacity = liftingCapacity;
        this.totalBodyCapacity = totalBodyCapacity;
    }
}
