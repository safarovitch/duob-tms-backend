package tj.abad.duobtms.database.model;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.Where;

import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Table;
import java.util.Objects;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "invoice_persons")
@SQLDelete(sql = "UPDATE invoice_persons SET deleted = true  WHERE id=?")
@Where(clause = "deleted = false")
public class InvoicePerson extends AbstractEntity {
    private String name;
    private String inn;
    private String address;
    private String country;
    @Enumerated(EnumType.ORDINAL)
    private InvoicePersonType type;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        InvoicePerson that = (InvoicePerson) o;
        return Objects.equals(name, that.name) && Objects.equals(inn, that.inn);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), name, inn);
    }
}
