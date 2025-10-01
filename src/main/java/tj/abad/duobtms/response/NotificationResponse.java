package tj.abad.duobtms.response;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class NotificationResponse {
    private Long id;

    @JsonFormat(pattern = "dd.MM.yyyy")
    private LocalDateTime createdDate;

    private String receiverCode;

    private String phoneNumber;

    private String message;

    private boolean received;

}
