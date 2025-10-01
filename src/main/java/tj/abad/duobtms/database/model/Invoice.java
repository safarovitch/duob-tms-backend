package tj.abad.duobtms.database.model;

import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.Where;

import javax.persistence.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Setter
@Getter
@NoArgsConstructor
@Entity
@Table(name = "invoices")
@SQLDelete(sql = "UPDATE invoices SET deleted = true WHERE id=?")
@Where(clause = "deleted = false")
public class Invoice extends AbstractEntity {
    @OneToOne
    @JoinColumn(name = "provider_id")
    private InvoicePerson provider;
    @OneToOne
    @JoinColumn(name = "receiver_id")
    private InvoicePerson receiver;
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
    private boolean copy;

    @ManyToOne
    @JoinColumn(name = "road_id")
    Road road;
    @OneToMany(mappedBy = "invoice", fetch = FetchType.LAZY)
    private List<CargoInvoice> cargoInvoices = new ArrayList<>();

    @Builder(builderMethodName = "invoiceBuilder")
    public Invoice(Long id, boolean deleted, LocalDateTime createdDate, LocalDateTime updatedDate, InvoicePerson provider, InvoicePerson receiver, Double percent, String number, Double currency, Double totalUsd,
                   Double totalTjs, Double quantity, Double weight, Double ccPriceUsd, Double ccPriceTjs, String description, String truckNumber, String trailerNumber, boolean copy, Road road) {
        super(id, deleted, createdDate, updatedDate);
        this.provider = provider;
        this.receiver = receiver;
        this.percent = percent;
        this.number = number;
        this.currency = currency;
        this.totalUsd = totalUsd;
        this.totalTjs = totalTjs;
        this.quantity = quantity;
        this.weight = weight;
        this.ccPriceUsd = ccPriceUsd;
        this.ccPriceTjs = ccPriceTjs;
        this.description = description;
        this.truckNumber = truckNumber;
        this.trailerNumber = trailerNumber;
        this.copy = copy;
        this.road = road;
    }
}
