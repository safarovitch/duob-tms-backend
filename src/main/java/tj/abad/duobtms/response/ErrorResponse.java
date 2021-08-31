package tj.abad.duobtms.response;

import lombok.Builder;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@Data
@RequiredArgsConstructor
@Builder
public class ErrorResponse {
    private final String type;
    private final String title;
    private final Integer status;
    private final String detail;
}

