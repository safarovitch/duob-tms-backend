package tj.abad.duobtms.exception;

import lombok.NoArgsConstructor;

@NoArgsConstructor
public class BalanceNotEnoughException extends DuobTmsException {
       public BalanceNotEnoughException(String message) {
        super(message);
    }
}
