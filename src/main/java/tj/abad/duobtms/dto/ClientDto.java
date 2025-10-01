package tj.abad.duobtms.dto;

import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
public class ClientDto extends AbstractDto {
    private String name;
    private String username;
    private String code;
    private String password;
    private String phoneNumber;
    private String birthdate;
    private String avatar;
    private String address;
    private double balance = 0.0;
    private double placeNumber = 0.0;
    private Long unconfirmedCredit = 0L;
    private double amount = 0.0;
    private BigDecimal creditBalance = BigDecimal.ZERO;

    @Builder(builderMethodName = "clientDtoBuilder")
    public ClientDto(Long id, LocalDateTime createDate, LocalDateTime updateDate, String name, String username, String code, String password, String phoneNumber, String birthdate,
                     String avatar, String address, double balance, BigDecimal creditBalance) {
        super(id, createDate, updateDate);
        this.name = name;
        this.username = username;
        this.code = code;
        this.password = password;
        this.phoneNumber = phoneNumber;
        this.birthdate = birthdate;
        this.avatar = avatar;
        this.address = address;
        this.balance = balance;
        this.creditBalance = creditBalance;
    }
}

