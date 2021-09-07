package tj.abad.duobtms.database.model;

import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;
import java.time.Instant;
import java.time.LocalDateTime;
import java.util.Objects;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "cargos")
@EntityListeners(CargoToPersistListener.class)
public class Cargo {
    @Id
    @GenericGenerator(name = "uuid2", strategy = "uuid2")
    @GeneratedValue(strategy = GenerationType.IDENTITY, generator = "uuid2")
    @Column(length = 36, nullable = false, updatable = false)
    private String id;
    @Column(unique = true)
    private String barcode;
    private Long syncDate;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "income_cargo_id")
    private IncomeCargo incomeCargo;

    @Builder(builderMethodName = "cargoBuilder")
    public Cargo(String id, String barcode, Long syncDate, IncomeCargo incomeCargo) {
        this.id = id;
        this.barcode = barcode;
        this.syncDate = syncDate;
        this.incomeCargo = incomeCargo;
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

class CargoToPersistListener {
    @PrePersist
    public void prePersist(Cargo entity) {
        entity.setSyncDate(Instant.now().toEpochMilli());
    }

    @PreUpdate
    @PostUpdate
    public void preUpdate(Cargo entity) {
        entity.setSyncDate(Instant.now().toEpochMilli());

    }

    @PreRemove
    @PostRemove
    public void preDelete(Cargo entity) {
        entity.setSyncDate(Instant.now().toEpochMilli());
    }
}
