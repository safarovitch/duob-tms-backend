package tj.abad.duobtms.request;

import lombok.Data;
import lombok.NoArgsConstructor;
import tj.abad.duobtms.database.model.CreditType;
import tj.abad.duobtms.dto.AbstractDto;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
public class ClientCreditRequest extends AbstractDto {
    Long clientId;
    Long warehouseId;
    BigDecimal amount;
    Long parentId;
    String description;
}
