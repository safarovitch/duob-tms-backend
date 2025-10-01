package tj.abad.duobtms.exception;

import lombok.NoArgsConstructor;

@NoArgsConstructor
public class RepeatAttemptException extends DuobTmsException{
    public RepeatAttemptException(String message) {
        super(message);
    }
}
