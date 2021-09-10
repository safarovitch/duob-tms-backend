package tj.abad.duobtms.database.model;

import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.persistence.*;
import java.time.LocalDateTime;
import java.util.Objects;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "cargos")
public class Cargo extends AbstractEntity {
    @Column(unique = true)
    private String barcode;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "income_cargo_id")
    private IncomeCargo incomeCargo;

    @Builder(builderMethodName = "cargoBuilder")
    public Cargo(Long id, boolean deleted, LocalDateTime createdDate, LocalDateTime updatedDate, String barcode) {
        super(id, deleted, createdDate, updatedDate);
        this.barcode = barcode;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        Cargo cargo = (Cargo) o;
        return barcode.equals(cargo.barcode);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), barcode);
    }
}
