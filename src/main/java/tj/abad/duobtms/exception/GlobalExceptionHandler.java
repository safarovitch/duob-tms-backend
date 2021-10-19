package tj.abad.duobtms.exception;

import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;
import tj.abad.duobtms.response.ErrorResponse;

import java.util.HashMap;
import java.util.Map;

@Order(Ordered.HIGHEST_PRECEDENCE)
@RestControllerAdvice
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {

    @ExceptionHandler(BadCredentialsException.class)
    public ResponseEntity<ErrorResponse> handleBadCredentialsException(BadCredentialsException exc) {
        return ResponseEntity.status(HttpStatus.FORBIDDEN).body(
                new ErrorResponse("errors/incorrect-user-pass",
                        "Username or password is incorrect", HttpStatus.FORBIDDEN.value(), exc.getMessage())
        );
    }

    @ExceptionHandler(ConflictToDeleteException.class)
    public ResponseEntity<ErrorResponse> handleConflictToDeleteException(ConflictToDeleteException exc) {
        return ResponseEntity.status(HttpStatus.CONFLICT).body(
                new ErrorResponse("delete/multi-relations",
                        "Невозможно удалить " + exc.attribute + " " + exc.attributeName + "!", HttpStatus.CONFLICT.value(), exc.getMessage())
        );
    }

    @ExceptionHandler(DuplicateException.class)
    public ResponseEntity<ErrorResponse> handleDuplicateException(DuplicateException exc) {
        StringBuilder st = new StringBuilder();
        if (exc.getUsername() != null) {
            st.append("Логин ").append(exc.getUsername());
        }
        if (exc.getCode() != null) {
            if (st.equals("")) st.append("или ");
            st.append("Код ").append(exc.getCode());
        }
        if (exc.getName() != null) {
            if (st.equals("")) st.append("или ");
            st.append("Имя ").append(exc.getName());
        }
        st.append(" уже существует!");
        return ResponseEntity.status(HttpStatus.CONFLICT).body(
                new ErrorResponse("duplicate/unique-constraint",
                        st.toString(), HttpStatus.CONFLICT.value(), exc.getMessage())
        );
    }

    @Override
    protected ResponseEntity<Object> handleMethodArgumentNotValid(MethodArgumentNotValidException ex,
                                                                  HttpHeaders headers, HttpStatus status, WebRequest request) {
        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult().getAllErrors().forEach((error) -> {
            String fieldName = ((FieldError) error).getField();
            String errorMessage = error.getDefaultMessage();
            errors.put(fieldName, errorMessage);
        });
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(
                new ErrorResponse("errors/validation",
                        "Validation errors", HttpStatus.BAD_REQUEST.value(), errors.toString()));
    }

    @ExceptionHandler(TrackExistOnRoadException.class)
    public ResponseEntity<ErrorResponse> handleEntityNotFound(TrackExistOnRoadException ex) {
        return ResponseEntity.status(HttpStatus.CONFLICT).body(
                new ErrorResponse("errors/server-error", ex.getMessage(),
                        HttpStatus.CONFLICT.value(), null)
        );
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleEntityNotFound(Exception ex) {
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(
                new ErrorResponse("errors/server-error", "Server error",
                        HttpStatus.INTERNAL_SERVER_ERROR.value(), ex.getMessage())
        );
    }

}
