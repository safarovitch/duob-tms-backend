package tj.abad.duobtms.exception;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class DuplicateException extends Exception {
    private String username;
    private String code;
    private String name;

    public DuplicateException(String username, String code, String name) {
//        super(username + code + name);
        this.username = username;
        this.code = code;
        this.name = name;
    }
}
