package tj.abad.duobtms.database.model;

import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.Where;

import javax.persistence.*;
import java.time.LocalDateTime;

@Setter
@Getter
@NoArgsConstructor
@Entity
@Table(name = "cargos_invoices")
@SQLDelete(sql = "UPDATE cargos_invoices SET deleted = true WHERE id=?")
@Where(clause = "deleted = false")
public class CargoInvoice extends AbstractEntity {
    Double quantity;
    Double weight;
    Double price;
    Double totalPrice;
    Double ccPrice;
    @OneToOne
    @JoinColumn(name = "custom_code_id")
    CustomCode customCode;
    @ManyToOne
    @JoinColumn(name = "invoice_id")
    Invoice invoice;

    @Builder(builderMethodName = "cargoInvoiceBuilder")
    public CargoInvoice(Long id, boolean deleted, LocalDateTime createdDate, LocalDateTime updatedDate, Double quantity, Double weight, Double price, Double totalPrice,
                        Double ccPrice, CustomCode customCode) {
        super(id, deleted, createdDate, updatedDate);
        this.quantity = quantity;
        this.weight = weight;
        this.price = price;
        this.totalPrice = totalPrice;
        this.ccPrice = ccPrice;
        this.customCode = customCode;
    }
}
