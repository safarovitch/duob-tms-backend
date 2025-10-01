package tj.abad.duobtms.database.model.application;

import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import tj.abad.duobtms.database.model.*;

import javax.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "application_cargo_issues")
public class ApplicationCargoIssue extends Application {
    @Column(unique = true)
    private String syncId;
    private Long syncDate;
    private String numberVehicle;
    private boolean credit;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "client_id")
    private Client client;

    @OneToMany(mappedBy = "application")
    private List<Cargo> cargos;
    @Column( columnDefinition = "BOOLEAN DEFAULT false")
    private boolean archived;

    @Builder(builderMethodName = "applicationCargoIssueBuilder")
    public ApplicationCargoIssue(Long id, boolean deleted, LocalDateTime createdDate, LocalDateTime updatedDate, Employee createdBy, Warehouse inWarehouse, MoneyUnit actualMoneyUnit,
                                 BigDecimal actualAmount, BigDecimal totalAmount, MoneyUnit convertMoneyUnit, BigDecimal currency, BigDecimal convertAmount, ApplicationStatus status,
                                 boolean adminApproval, String description, String images, String syncId, Long syncDate, String numberVehicle, boolean credit, Client client, List<Cargo> cargos, boolean archived) {
        super(id, deleted, createdDate, updatedDate, createdBy, inWarehouse, actualMoneyUnit, actualAmount, totalAmount, convertMoneyUnit, currency, convertAmount, status, adminApproval, description, images);
        this.syncId = syncId;
        this.syncDate = syncDate;
        this.numberVehicle = numberVehicle;
        this.credit = credit;
        this.client = client;
        this.cargos = cargos;
        this.archived = archived;
    }


    public void addCargo(Cargo cargo) {
        this.getCargos().add(cargo);
        cargo.setApplication(this);
    }

    public void removeCargo(Cargo cargo) {
        this.getCargos().remove(cargo);
        cargo.setApplication(null);
    }

    public void removeCargos() {
        Iterator<Cargo> iterator = this.cargos.iterator();
        while (iterator.hasNext()) {
            var cargo = iterator.next();
            cargo.setApplication(null);
            iterator.remove();
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        ApplicationCargoIssue that = (ApplicationCargoIssue) o;
        return Objects.equals(syncId, that.syncId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), syncId);
    }
}
