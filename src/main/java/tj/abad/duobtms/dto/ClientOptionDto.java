package tj.abad.duobtms.dto;

import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class ClientOptionDto {
    private Long id;
    private String name;

    @Builder(builderMethodName = "clientOptionDtoBuilder")
    public ClientOptionDto(Long id, String name) {
        this.id = id;
        this.name = name;
    }
}
