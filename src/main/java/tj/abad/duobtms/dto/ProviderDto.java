package tj.abad.duobtms.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotBlank;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProviderDto extends AbstractDto{

    @NotBlank(message = "Field must be filled")
    private String name;
    @NotBlank(message = "Field must be filled")
    private String code;
    @NotBlank(message = "Field must be filled")
    private String address;
    @NotBlank(message = "Field must be filled")
    private String phoneNumber;

}
