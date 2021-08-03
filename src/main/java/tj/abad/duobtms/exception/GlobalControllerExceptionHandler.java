package tj.abad.duobtms.exception;

import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import tj.abad.duobtms.ui.response.ErrorResponse;

@Order(Ordered.LOWEST_PRECEDENCE)
@RestControllerAdvice
public class GlobalControllerExceptionHandler {

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleEntityNotFound(Exception ex) {
        return ResponseEntity.status(HttpStatus.FORBIDDEN).body(
                new ErrorResponse("errors/incorrect-user-pass", "Send a email error",
                        HttpStatus.INTERNAL_SERVER_ERROR.value(), ex.getMessage())
        );
    }

}
