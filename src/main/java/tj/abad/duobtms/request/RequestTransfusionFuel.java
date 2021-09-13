package tj.abad.duobtms.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RequestTransfusionFuel {
    private Long fromTrack;
    private Long toTrack;
    private double volume;
    private String description;
}
