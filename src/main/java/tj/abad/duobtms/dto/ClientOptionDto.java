package tj.abad.duobtms.dto;

import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class ClientOptionDto {
    private Long id;
    private String name;
    private String code;
    private double balance;

    @Builder(builderMethodName = "clientOptionDtoBuilder")
    public ClientOptionDto(Long id, String name, String code, double balance) {
        this.id = id;
        this.name = name;
        this.code = code;
        this.balance = balance;
    }
}
