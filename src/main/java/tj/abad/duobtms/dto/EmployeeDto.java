package tj.abad.duobtms.dto;

import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import tj.abad.duobtms.database.model.MoneyUnit;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;

@Getter
@Setter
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
    private BigDecimal secondaryBalance = new BigDecimal("0.00");
    private BigDecimal balanceUSD = new BigDecimal("0.00");
    private MoneyUnit secondaryMoneyUnit;
    private List<RoleDto> roles = List.of();

    @Builder(builderMethodName = "employeeDtoBuilder")
    public EmployeeDto(Long id, LocalDateTime createdDate, LocalDateTime updatedDate, String name, String username,
                       String password, String avatar, boolean accountability, String birthdate, String phoneNumber,
                       String address, Long warehouseId, WarehouseDto warehouseDto, List<Long> rolesId,
                       String code, BigDecimal secondaryBalance, BigDecimal balanceUSD, MoneyUnit secondaryMoneyUnit, List<RoleDto> roles) {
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
        this.secondaryBalance = secondaryBalance;
        this.balanceUSD = balanceUSD;
        this.secondaryMoneyUnit = secondaryMoneyUnit;
        this.roles = roles;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        EmployeeDto that = (EmployeeDto) o;
        return Objects.equals(username, that.username);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), username);
    }
}
