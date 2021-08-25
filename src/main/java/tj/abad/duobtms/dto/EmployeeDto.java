package tj.abad.duobtms.dto;

import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;
import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
public class EmployeeDto extends AbstractDto {
    @NotBlank
    @Size(max = 255, message = "Size must not be bigger than 255")
    private String name;
    private String username;
    private String password;
    private String avatar;
    private String birthdate;
    private String phoneNumber;
    private String address;
    private Long warehouseId;
    private WarehouseDto warehouseDto;
    private List<Long> rolesId;
    private String code;
    private List<RoleDto> roles = List.of();

    @Builder(builderMethodName = "employeeDtoBuilder")
    public EmployeeDto(Long id, LocalDateTime createDate, LocalDateTime updateDate, String name, String username, String password, String birthdate,
                       String phoneNumber, String address, String code, String avatar,
                       List<Long> rolesId, List<RoleDto> roles, Long warehouseId, WarehouseDto warehouseDto) {
        super(id, createDate, updateDate);
        this.name = name;
        this.username = username;
        this.password = password;
        this.birthdate = birthdate;
        this.phoneNumber = phoneNumber;
        this.address = address;
        this.code = code;
        this.avatar = avatar;
        this.rolesId = rolesId;
        this.roles = roles;
        this.warehouseId = warehouseId;
        this.warehouseDto = warehouseDto;
    }
}
