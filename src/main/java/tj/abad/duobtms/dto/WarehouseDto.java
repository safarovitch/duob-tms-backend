package tj.abad.duobtms.dto;

import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotBlank;
import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
public class WarehouseDto extends AbstractDto {
    @NotBlank(message = "Field must be filled")
    private String name;

    @Builder(builderMethodName = "warehouseDtoBuilder")
    public WarehouseDto(Long id, LocalDateTime createdDate,
                        LocalDateTime updatedDate, String name) {
        super(id, createdDate, updatedDate);
        this.name = name;
    }

}
