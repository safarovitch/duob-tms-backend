//package tj.abad.duobtms.exception;
//
//import org.springframework.core.annotation.Order;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.security.authentication.BadCredentialsException;
//import org.springframework.validation.FieldError;
//import org.springframework.web.bind.MethodArgumentNotValidException;
//import org.springframework.web.bind.annotation.ExceptionHandler;
//import org.springframework.web.bind.annotation.RestControllerAdvice;
//import tj.abad.duobtms.response.ErrorResponse;
//
//import java.util.HashMap;
//import java.util.Map;
//
//@Order
//@RestControllerAdvice
//public class GlobalControllerExceptionHandler {
//
//    @ExceptionHandler(BadCredentialsException.class)
//    public ResponseEntity<ErrorResponse> handleBadCredentialsException(BadCredentialsException exc) {
//        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(
//                new ErrorResponse("errors/incorrect-user-pass",
//                        "Username or password is incorrect", HttpStatus.BAD_REQUEST.value(), exc.getMessage())
//        );
//    }
//
//    @ExceptionHandler(MethodArgumentNotValidException.class)
//    public ResponseEntity<ErrorResponse>  handleValidationExceptions(
//            MethodArgumentNotValidException exc) {
//        Map<String, String> errors = new HashMap<>();
//        exc.getBindingResult().getAllErrors().forEach((error) -> {
//            String fieldName = ((FieldError) error).getField();
//            String errorMessage = error.getDefaultMessage();
//            errors.put(fieldName, errorMessage);
//        });
//        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(
//                new ErrorResponse("errors/validation",
//                        "Validation errors", HttpStatus.BAD_REQUEST.value(), errors.toString()));
//    }
//
//    @ExceptionHandler(Exception.class)
//    public ResponseEntity<ErrorResponse> handleEntityNotFound(Exception ex) {
//        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(
//                new ErrorResponse("errors/server-error", "Server error",
//                        HttpStatus.INTERNAL_SERVER_ERROR.value(), ex.getMessage())
//        );
//    }
//
//}
