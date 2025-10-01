package tj.abad.duobtms.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotBlank;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProviderDto extends AbstractDto {

    @NotBlank(message = "Field must be filled")
    private String name;
    @NotBlank(message = "Field must be filled")
    private String code;
    @NotBlank(message = "Field must be filled")
    private String address;
    @NotBlank(message = "Field must be filled")
    private String phoneNumber;

    @Builder(builderMethodName = "providerDtoBuilder")
    public ProviderDto(Long id, LocalDateTime createdDate, LocalDateTime updatedDate,
                       String name, String code, String address, String phoneNumber) {
        super(id, createdDate, updatedDate);
        this.name = name;
        this.code = code;
        this.address = address;
        this.phoneNumber = phoneNumber;
    }
}
