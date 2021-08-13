package tj.abad.duobtms.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@NoArgsConstructor
public class EmployeeDto extends AbstractDto {
    private String name;
    private String username;
    private String password;
    private String birthdate;
    private String phoneNumber;
    private String address;
    private String code;

    @Builder(builderMethodName = "employeeDtoBuilder")
    public EmployeeDto(Long id, Date createDate, Date updateDate, String name, String username, String password, String birthdate,
                       String phoneNumber, String address, String code) {
        super(id, createDate, updateDate);
        this.name = name;
        this.username = username;
        this.password = password;
        this.birthdate = birthdate;
        this.phoneNumber = phoneNumber;
        this.address = address;
        this.code = code;
    }
}
