package tj.abad.duobtms.exception;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class ConflictToDeleteException extends RuntimeException {
    String attribute;
    String attributeName;

    public ConflictToDeleteException(String attribute, String attributeName) {
        this.attribute = attribute;
        this.attributeName = attributeName;
    }
}
