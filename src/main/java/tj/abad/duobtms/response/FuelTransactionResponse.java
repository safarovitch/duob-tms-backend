package tj.abad.duobtms.response;

import lombok.Builder;
import lombok.Data;

import java.util.Set;

@Data
@Builder
public class FuelTransactionResponse {
    private Long id;
    private String type;
    private String createdDate;
    private Set<String> roles;
    private double volume;
    private String fromTruck;
    private String toTruck;
    private String description;
}
