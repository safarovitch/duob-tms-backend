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

    String getReceiver();

    String getNumber();

    Double getPercent();

    Double getCurrency();

    Double getTotalUsd();

    Double getTotalTjs();

    Double getQuantity();

    Double getWeight();

    Double getCcPriceUsd();

    Double getCcPriceTjs();

    String getDescription();

    String getTruckNumber();

    String getTrailerNumber();

    @Value("#{target.cargoInvoices}")
    List<CargoInvoiceProjection> getCargoInvoiceProjection();
}

