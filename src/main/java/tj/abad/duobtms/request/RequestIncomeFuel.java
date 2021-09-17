package tj.abad.duobtms.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RequestIncomeFuel {
    private double volume;
    private String description;
}
