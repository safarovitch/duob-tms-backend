package tj.abad.duobtms.exception;

import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.exception.ExceptionUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.dao.DuplicateKeyException;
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

import javax.persistence.EntityNotFoundException;
import java.util.Objects;

@Order(Ordered.HIGHEST_PRECEDENCE)
@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {

    public static final String TRACE = "trace";
    public static final String DUPLICATE_KEY_EXCEPTION_PREFIX = " уже существует";

    @Value("${abad.trace:false}")
    private boolean printStackTrace;

    @ExceptionHandler(BadCredentialsException.class)
    public ResponseEntity<Object> handleBadCredentialsException(BadCredentialsException exception, WebRequest request) {
        return buildErrorResponse("Bad credentials exception", exception, HttpStatus.FORBIDDEN, request);
    }

    @ExceptionHandler(ConflictToDeleteException.class)
    public ResponseEntity<Object> handleConflictToDelete(ConflictToDeleteException exception, WebRequest request) {
        return buildErrorResponse(
                "Entity used as reference occurred",
                exception,
                HttpStatus.CONFLICT,
                request
        );
    }

    @ExceptionHandler(MoneyOrCargoBalanceOnRoadExistException.class)
    public ResponseEntity<Object> handleMoneyOrCargoBalanceOnRoad(MoneyOrCargoBalanceOnRoadExistException exception, WebRequest request) {
        return buildErrorResponse(
                "Money or cargo balance exception",
                exception,
                HttpStatus.CONFLICT,
                request
        );
    }

    @ExceptionHandler(RepeatAttemptException.class)
    public ResponseEntity<Object> handleConflictToDelete(RepeatAttemptException exception, WebRequest request) {
        return buildErrorResponse(
                "Repeat attempt occurred",
                exception,
                HttpStatus.CONFLICT,
                request
        );
    }

    @ExceptionHandler(DuplicateKeyException.class)
    public ResponseEntity<Object> handleDuplicateKey(DuplicateKeyException exception, WebRequest request) {
        return buildErrorResponse(
                exception.getMessage() + DUPLICATE_KEY_EXCEPTION_PREFIX,
                "Entity key duplicate occurred",
                exception,
                HttpStatus.CONFLICT,
                request
        );
    }

    @ExceptionHandler(TruckExistOnRoadException.class)
    public ResponseEntity<Object> handleEntityNotFound(TruckExistOnRoadException exception, WebRequest request) {
        return buildErrorResponse(
                "Truck exist on road occurred",
                exception,
                HttpStatus.CONFLICT,
                request
        );
    }

    @ExceptionHandler(BalanceNotEnoughException.class)
    public ResponseEntity<Object> handleBalanceNotEnough(BalanceNotEnoughException exception, WebRequest request) {
        return buildErrorResponse(
                "Not enough money error occurred",
                exception,
                HttpStatus.NOT_ACCEPTABLE,
                request
        );
    }

    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity<Object> handleBalanceNotEnough(EntityNotFoundException exception, WebRequest request) {
        return buildErrorResponse(
                "Entity not found occurred",
                exception,
                HttpStatus.NOT_FOUND,
                request
        );
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Object> handleAllUncaughtException(Exception exception, WebRequest request) {
        log.error("Unknown error occurred", exception);
        return buildErrorResponse(
                "Unknown error occurred",
                exception,
                HttpStatus.INTERNAL_SERVER_ERROR,
                request
        );
    }

    @Override
    protected ResponseEntity<Object> handleMethodArgumentNotValid(MethodArgumentNotValidException ex,
                                                                  HttpHeaders headers, HttpStatus status, WebRequest request) {

        var errorResponse = new ErrorResponse("Validation errors", status.value(), "Validation error. Check 'errors' field for details");

        for (FieldError fieldError : ex.getBindingResult().getFieldErrors()) {
            errorResponse.addValidationError(fieldError.getField(), fieldError.getDefaultMessage());
        }

        return ResponseEntity.unprocessableEntity().body(errorResponse);
    }

    @Override
    protected ResponseEntity<Object> handleExceptionInternal(Exception ex, Object body, HttpHeaders headers, HttpStatus status, WebRequest request) {
        return buildErrorResponse("Errors", ex, status, request);
    }


    private ResponseEntity<Object> buildErrorResponse(
            String massage,
            Exception exception,
            HttpStatus httpStatus,
            WebRequest request
    ) {

        return buildErrorResponse(exception.getMessage(), massage, exception, httpStatus, request);
    }

    private ResponseEntity<Object> buildErrorResponse(
            String title,
            String massage,
            Exception exception,
            HttpStatus httpStatus,
            WebRequest request
    ) {
        var errorResponse = new ErrorResponse(
                title,
                httpStatus.value(),
                massage
        );

        if (printStackTrace && isTraceOn(request)) {
            errorResponse.setStackTrace(ExceptionUtils.getStackTrace(exception));
        }
        return ResponseEntity.status(httpStatus).body(errorResponse);
    }

    private boolean isTraceOn(WebRequest request) {
        String[] value = request.getParameterValues(TRACE);
        return Objects.nonNull(value)
                && value.length > 0
                && value[0].contentEquals("true");
    }


}
