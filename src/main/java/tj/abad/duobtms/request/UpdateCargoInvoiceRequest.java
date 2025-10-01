package tj.abad.duobtms.request;

import lombok.Data;
import lombok.NoArgsConstructor;
import tj.abad.duobtms.dto.AbstractDto;

@Data
@NoArgsConstructor
public class UpdateCargoInvoiceRequest extends AbstractDto {
    Long customCodeId ;
    Double quantity;
    Double weight;
    Double price;
    Double totalPrice;
    Double ccPrice;
}
