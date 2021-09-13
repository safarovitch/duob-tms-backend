package tj.abad.duobtms.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class FuelTransactionResponse {
    private Long id;
    private String type;
    private String date;
    private String roles;
    private double volume;
    private String fromTrack;
    private String toTrack;
    private String description;
}
