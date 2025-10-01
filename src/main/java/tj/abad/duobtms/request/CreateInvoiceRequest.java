package tj.abad.duobtms.request;

import lombok.Data;
import lombok.NoArgsConstructor;
import tj.abad.duobtms.dto.AbstractDto;

@Data
@NoArgsConstructor
public class CreateInvoiceRequest extends AbstractDto {
    private Long roadId;
    private Double percent;
    private Long providerId;
    private Long receiverId;
    private String number;
    private String description;
}
