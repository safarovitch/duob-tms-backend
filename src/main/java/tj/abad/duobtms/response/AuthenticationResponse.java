package tj.abad.duobtms.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AuthenticationResponse implements Serializable {

    private static final long serialVersionUID = 3586498810168119898L;

    private String jwt;
    private Long userId;
    private String name;
    private String avatar;
    private List<String> roles;
    private Long warehouseId;
    private double balance;
}
