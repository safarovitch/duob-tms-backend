package tj.abad.duobtms.exception;

import lombok.NoArgsConstructor;

@NoArgsConstructor
public class DuobTmsException extends RuntimeException {

    public DuobTmsException(String message) {
        super(message);
    }

    public DuobTmsException(String message, Throwable cause) {
        super(message, cause);
    }
}
