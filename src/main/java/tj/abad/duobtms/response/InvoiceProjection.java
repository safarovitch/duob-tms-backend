package tj.abad.duobtms.response;

import com.fasterxml.jackson.annotation.JsonFormat;
import org.springframework.beans.factory.annotation.Value;

import java.time.LocalDateTime;
import java.util.List;

public interface InvoiceProjection {
    Long getId();

    @JsonFormat(pattern = "dd.MM.yyyy")
    LocalDateTime getCreatedDate();

    String getProvider();

    boolean getCopy();

    String getReceiver();

    String getNumber();

    Double getPercent();

    Double getCurrency();

    @Value("#{@roadUtils.round(target.totalUsd, 3)}")
    Double getTotalUsd();

    @Value("#{@roadUtils.round(target.totalTjs, 3)}")
    Double getTotalTjs();

    @Value("#{@roadUtils.round(target.quantity, 3)}")
    Double getQuantity();

    @Value("#{@roadUtils.round(target.weight, 3)}")
    Double getWeight();

    @Value("#{@roadUtils.round(target.ccPriceUsd, 3)}")
    Double getCcPriceUsd();

    @Value("#{@roadUtils.round(target.ccPriceTjs, 3)}")
    Double getCcPriceTjs();

    String getDescription();

    String getTruckNumber();

    String getTrailerNumber();

    @Value("#{target.cargoInvoices}")
    List<CargoInvoiceProjection> getCargoInvoiceProjection();
}

