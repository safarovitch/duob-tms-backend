package tj.abad.duobtms.database.projection;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.time.LocalDateTime;

public interface NotificationPrivatedResponse {
    @JsonFormat(pattern = "dd.MM.yyyy")
    LocalDateTime getCreatedDate();

    String getMessage();

    String getName();
}
