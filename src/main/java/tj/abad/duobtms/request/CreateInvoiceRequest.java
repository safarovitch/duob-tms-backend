package tj.abad.duobtms.request;

import lombok.Data;
import lombok.NoArgsConstructor;
import tj.abad.duobtms.dto.AbstractDto;

@Data
@NoArgsConstructor
public class CreateInvoiceRequest extends AbstractDto {
    Long roadId;
    Double percent;
    String provider;
    String receiver;
    String number;
    String description;
}
