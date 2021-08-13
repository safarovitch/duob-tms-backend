package tj.abad.duobtms.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotBlank;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class WarehouseDto extends AbstractDto {
    @NotBlank(message = "Field must be filling")
    private String name;
    @NotBlank(message = "Field must be filling")
    private String address;
}
