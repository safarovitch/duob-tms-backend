package tj.abad.duobtms.response;

import com.fasterxml.jackson.annotation.JsonFormat;
import org.springframework.beans.factory.annotation.Value;

import java.time.LocalDateTime;

public interface CargoInvoiceProjection {
    Long getId();

    @Value("#{target.customCode.id}")
    Long getCustomCodeId();

    @Value("#{target.customCode.product.id}")
    Long getProductId();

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

    @Value("#{@roadUtils.round(target.price, 3)}")
    Double getPrice();

    @Value("#{@roadUtils.round(target.totalPrice, 3)}")
    Double getTotalPrice();

    @Value("#{@roadUtils.round(target.ccPrice, 3)}")
    Double getCcPrice();
}
