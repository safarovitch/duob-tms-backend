package tj.abad.duobtms.database.model;

import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.Where;
import tj.abad.duobtms.database.model.application.ApplicationCargoIssue;

import javax.persistence.*;
import java.time.Instant;
import java.time.LocalDateTime;
import java.util.Objects;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "cargos")
@SQLDelete(sql = "UPDATE cargos SET deleted = true WHERE id=?")
@Where(clause = "deleted = false")
@EntityListeners(CargoToPersistListener.class)
public class Cargo {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    private String syncId;

    private boolean deleted = Boolean.FALSE;
    @Column(unique = true)
    private String barcode;
    private Long syncDate;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "income_cargo_id")
    private IncomeCargo incomeCargo;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "warehouse_id")
    private Warehouse warehouse;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "road_id")
    private Road road;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "application_id")
    private ApplicationCargoIssue application;

    @ManyToOne
    @JoinColumn(name = "cargo_storageId")
    private CargoStorage cargoStorage;

    @Column(columnDefinition = "text")
    private String description;

    @Enumerated(EnumType.STRING)
    private CargoStatus status;
    private LocalDateTime arrivalDate;
    private LocalDateTime dateOfIssue;
    private LocalDateTime dateOfReturn;
    private String createdDate;
    private LocalDateTime updatedDate;
    @Column( columnDefinition = "BOOLEAN DEFAULT false")
    private boolean archived;

    @Builder(builderMethodName = "cargoBuilder")
    public Cargo(Long id, String syncId, boolean deleted, String barcode, Long syncDate, IncomeCargo incomeCargo,
                 Warehouse warehouse, Road road, ApplicationCargoIssue application, CargoStorage cargoStorage,
                 String description, CargoStatus status, LocalDateTime arrivalDate, LocalDateTime dateOfIssue,
                 LocalDateTime dateOfReturn, String createdDate, LocalDateTime updatedDate, boolean archived) {
        this.id = id;
        this.syncId = syncId;
        this.deleted = deleted;
        this.barcode = barcode;
        this.syncDate = syncDate;
        this.incomeCargo = incomeCargo;
        this.warehouse = warehouse;
        this.road = road;
        this.application = application;
        this.cargoStorage = cargoStorage;
        this.description = description;
        this.status = status;
        this.arrivalDate = arrivalDate;
        this.dateOfIssue = dateOfIssue;
        this.dateOfReturn = dateOfReturn;
        this.createdDate = createdDate;
        this.updatedDate = updatedDate;
        this.archived = archived;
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

    public CargoStatus getStatus() {
        return status;
    }
}

class CargoToPersistListener {
    @PrePersist
    public void prePersist(Cargo entity) {
        entity.setUpdatedDate(LocalDateTime.now());
        entity.setSyncDate(Instant.now().toEpochMilli());
    }

    @PreUpdate
    @PostUpdate
    public void preUpdate(Cargo entity) {
        entity.setUpdatedDate(LocalDateTime.now());
        entity.setSyncDate(Instant.now().toEpochMilli());
    }

    @PreRemove
    @PostRemove
    public void preDelete(Cargo entity) {
        entity.setSyncDate(Instant.now().toEpochMilli());
    }
}
