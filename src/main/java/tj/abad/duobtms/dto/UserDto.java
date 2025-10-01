package tj.abad.duobtms.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserDto extends AbstractDto {
    private String name;
    private String username;
    private String password;

    @Builder(builderMethodName = "userDtoBuilder")
    public UserDto(Long id, LocalDateTime createdDate, LocalDateTime updatedDate, String name,
                   String username, String password) {
        super(id, createdDate, updatedDate);
        this.name = name;
        this.username = username;
        this.password = password;
    }
}
