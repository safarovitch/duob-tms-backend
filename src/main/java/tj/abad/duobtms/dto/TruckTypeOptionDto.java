package tj.abad.duobtms.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class TruckTypeOptionDto {
    private Long id;
    private String name;
}
