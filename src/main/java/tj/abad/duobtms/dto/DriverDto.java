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
public class DriverDto extends AbstractDto {

    @NotBlank(message = "Field must be filled")
    private String name;
    private String phoneNumber;
    private String address;

    @Builder(builderMethodName = "driverBuilder")
    public DriverDto(Long id, LocalDateTime createdDate, LocalDateTime updatedDate, String name, String phoneNumber, String address) {
        super(id, createdDate, updatedDate);
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.address = address;
    }
}
