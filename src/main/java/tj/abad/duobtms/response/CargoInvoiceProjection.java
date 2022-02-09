package tj.abad.duobtms.response;

import com.fasterxml.jackson.annotation.JsonFormat;
import org.springframework.beans.factory.annotation.Value;

import java.time.LocalDateTime;

public interface CargoInvoiceProjection {
    Long getId();

    @Value("#{target.customCode.id}")
    Long getCustomCodeId();

    @Value("#{target.customCode.price}")
    Double getCustomCodePrice();

    @JsonFormat(pattern = "dd.MM.yyyy")
    LocalDateTime getCreatedDate();

    @Value("#{target.customCode.kgPerPlace}")
    Double getCustomCodeKgPerPlace();

    @Value("#{target.customCode.baseRate + 18}")
    Double getCustomCodePercent();

    Double getQuantity();

    Double getWeight();

    Double getPrice();

    Double getTotalPrice();

    Double getCcPrice();
}
