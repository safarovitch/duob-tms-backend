package tj.abad.duobtms.exception;

import lombok.NoArgsConstructor;

@NoArgsConstructor
public class MoneyOrCargoBalanceOnRoadExistException extends DuobTmsException {
    public MoneyOrCargoBalanceOnRoadExistException(String message) {
        super(message);
    }
}