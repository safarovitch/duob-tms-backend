package tj.abad.duobtms.request;

import lombok.Data;
import lombok.NoArgsConstructor;
import tj.abad.duobtms.dto.AbstractDto;

import java.util.List;

@Data
@NoArgsConstructor
public class UpdateInvoiceRequest extends AbstractDto {
    String provider;
    String receiver;
    Double percent;
    String number;
    Double totalUsd;
    Double totalTjs;
    Double quantity;
    Double weight;
    Double ccPriceUsd;
    Double ccPriceTjs;
    String description;
    List<UpdateCargoInvoiceRequest> cargoInvoiceRequestList;
}

