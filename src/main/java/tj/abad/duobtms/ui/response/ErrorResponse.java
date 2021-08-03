package tj.abad.duobtms.ui.response;

import lombok.*;

@Data
@RequiredArgsConstructor
@Builder
public class ErrorResponse {
    private final String type;
    private final String title;
    private final Integer status;
    private final String detail;
}

