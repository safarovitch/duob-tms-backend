package tj.abad.duobtms.request;

import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.domain.PageRequest;
import tj.abad.duobtms.database.model.EmployeeAccountType;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Data
@NoArgsConstructor
public class EmployeeAccountGetRequest {
    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
    private int size = 10;
    private int page = 1;
    private Long employeeId;
    private EmployeeAccountType type;
    private String from;
    private String to;

    public PageRequest page() {
        return PageRequest.of(page - 1, size);
    }

    public LocalDateTime parsedFrom() {
        from += " 00:00";
        return LocalDateTime.parse(from, formatter);
    }

    public LocalDateTime parsedTo() {
        to += " 23:59";
        return LocalDateTime.parse(to, formatter);
    }
}
