package tj.abad.duobtms.request;

import lombok.Data;
import lombok.NoArgsConstructor;
import tj.abad.duobtms.database.model.EmployeeAccountType;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
public class EmployeeAccountGetRequest {
    private Long employeeId;
    private EmployeeAccountType type;
    private LocalDateTime from;
    private LocalDateTime to;
}
