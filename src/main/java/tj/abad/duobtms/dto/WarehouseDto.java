package tj.abad.duobtms.dto;

import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotBlank;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
public class WarehouseDto extends AbstractDto {
    @NotBlank(message = "Field must be filled")
    private String name;
    @NotBlank(message = "Field must be filled")
    private String address;

    @Builder(builderMethodName = "warehouseDtoBuilder")
    public WarehouseDto(Long id, LocalDateTime createdDate, LocalDateTime updatedDate, String name,
                        String address) {
        super(id, createdDate, updatedDate);
        this.name = name;
        this.address = address;
    }
}
