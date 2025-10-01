package tj.abad.duobtms.request;

import lombok.Data;
import lombok.NoArgsConstructor;
import tj.abad.duobtms.dto.AbstractDto;

import java.util.List;

@Data
@NoArgsConstructor
public class UpdateInvoiceRequest extends AbstractDto {
    private Long providerId;
    private Long receiverId;
    private Double percent;
    private String number;
    private Double currency;
    private Double totalUsd;
    private Double totalTjs;
    private Double quantity;
    private Double weight;
    private Double ccPriceUsd;
    private Double ccPriceTjs;
    private String description;
    private String truckNumber;
    private String trailerNumber;
    private List<UpdateCargoInvoiceRequest> cargoInvoiceRequestList;
}

