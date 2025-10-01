package tj.abad.duobtms.exception;

import lombok.NoArgsConstructor;

@NoArgsConstructor
public class ConflictToDeleteException extends DuobTmsException {

    public ConflictToDeleteException(String message) {
        super(message);
    }
}
