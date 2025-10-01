package tj.abad.duobtms.dto;

import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
public class CargoStorageDto extends AbstractDto {

    private Double price;
    private int freeTime;

    @Builder(builderMethodName = "storageBuilder")
    public CargoStorageDto(Long id, LocalDateTime createdDate, LocalDateTime updatedDate, Double price, int freeTime) {
        super(id, createdDate, updatedDate);
        this.price = price;
        this.freeTime = freeTime;
    }
}
