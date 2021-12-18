package tj.abad.duobtms.database.model;

import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.Where;
import org.hibernate.envers.Audited;
import org.hibernate.envers.NotAudited;
import org.hibernate.envers.RelationTargetAuditMode;
import tj.abad.duobtms.database.model.application.ApplicationCargoIssue;

import javax.persistence.*;
import java.time.Instant;
import java.time.LocalDateTime;
import java.util.Objects;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Audited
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
    @Audited( targetAuditMode = RelationTargetAuditMode.NOT_AUDITED )
    private Warehouse warehouse;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "road_id")
    @Audited( targetAuditMode = RelationTargetAuditMode.NOT_AUDITED )
    private Road road;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "application_id")
    @Audited( targetAuditMode = RelationTargetAuditMode.NOT_AUDITED )
    private ApplicationCargoIssue application;

    @Column(columnDefinition = "text")
    private String description;

    @Enumerated(EnumType.STRING)
    private CargoStatus status;
    private LocalDateTime arrivalDate;
    private LocalDateTime dateOfIssue;
    private LocalDateTime dateOfReturn;
    private String createdDate;

    @Builder(builderMethodName = "cargoBuilder")
    public Cargo(Long id, String syncId, String barcode, Long syncDate, IncomeCargo incomeCargo, Warehouse warehouse,
                 Road road, ApplicationCargoIssue application, String description, CargoStatus status,
                 LocalDateTime arrivalDate, LocalDateTime dateOfIssue, LocalDateTime dateOfReturn, String createdDate) {
        this.id = id;
        this.syncId = syncId;
        this.barcode = barcode;
        this.syncDate = syncDate;
        this.incomeCargo = incomeCargo;
        this.warehouse = warehouse;
        this.road = road;
        this.application = application;
        this.description = description;
        this.status = status;
        this.arrivalDate = arrivalDate;
        this.dateOfIssue = dateOfIssue;
        this.dateOfReturn = dateOfReturn;
        this.createdDate = createdDate;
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
