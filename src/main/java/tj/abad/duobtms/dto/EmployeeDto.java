package tj.abad.duobtms.dto;

import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;
import java.math.BigDecimal;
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
    private boolean accountability;
    private String birthdate;
    private String phoneNumber;
    private String address;
    private Long warehouseId;
    private WarehouseDto warehouseDto;
    private List<Long> rolesId;
    private String code;
    private BigDecimal balanceTJS = new BigDecimal("0.00");
    private BigDecimal balanceUSD = new BigDecimal("0.00");
    private List<RoleDto> roles = List.of();

    @Builder(builderMethodName = "employeeDtoBuilder")
    public EmployeeDto(Long id, LocalDateTime createdDate, LocalDateTime updatedDate, @NotBlank @Size(max = 255, message = "Size must not be bigger than 255") String name,
                       String username, String password, String avatar, boolean accountability, String birthdate, String phoneNumber, String address,
                       Long warehouseId, WarehouseDto warehouseDto, List<Long> rolesId, String code, BigDecimal balanceTJS, BigDecimal balanceUSD, List<RoleDto> roles) {
        super(id, createdDate, updatedDate);
        this.name = name;
        this.username = username;
        this.password = password;
        this.avatar = avatar;
        this.accountability = accountability;
        this.birthdate = birthdate;
        this.phoneNumber = phoneNumber;
        this.address = address;
        this.warehouseId = warehouseId;
        this.warehouseDto = warehouseDto;
        this.rolesId = rolesId;
        this.code = code;
        this.balanceTJS = balanceTJS;
        this.balanceUSD = balanceUSD;
        this.roles = roles;
    }
}
