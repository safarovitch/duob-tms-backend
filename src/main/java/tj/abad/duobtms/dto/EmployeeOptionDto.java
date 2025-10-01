package tj.abad.duobtms.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class EmployeeOptionDto {
    private Long id;
    private String name;
}
