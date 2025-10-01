package tj.abad.duobtms.response;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TruckForRoadResponse {
    private Long id;
    private String number;
    private String driverName;
    private String trailerNumber;
    private Double weight;
}
