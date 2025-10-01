package tj.abad.duobtms.database.model;

import lombok.*;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.Where;
import org.hibernate.envers.Audited;
import org.hibernate.envers.NotAudited;
import org.hibernate.envers.RelationTargetAuditMode;

import javax.persistence.*;
import java.time.Instant;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@NoArgsConstructor
@Getter
@Setter
@EntityListeners(IncomeCargoToPersistListener.class)
@Entity
@Audited
@Table(name = "income_cargos")
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@SQLDelete(sql = "UPDATE income_cargos SET deleted = true WHERE id=?")
@Where(clause = "deleted = false")
public class IncomeCargo {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    @EqualsAndHashCode.Include
    private String syncId;
    private boolean deleted;
    @Column(columnDefinition = "BOOLEAN DEFAULT false")
    private boolean archived;
    private LocalDateTime createdDate;
    private LocalDateTime updatedDate;
    @EqualsAndHashCode.Include
    private Long syncDate;
    private double weightCargo;
    private double lengthCargo;
    private double widthCargo;
    private double heightCargo;
    private boolean groupCargo;
    private int qtyInGroup;
    private String typeCalculation;
    @Column(columnDefinition = "decimal(10,2) default 0.00")
    private double priceOne;
    private double discount;
    @Column(columnDefinition = "decimal(10,3) default 0.000")
    private double totalWeight;
    @Column(columnDefinition = "decimal(10,2) default 0.00")
    private double amount;
    @Column(columnDefinition = "decimal(10,2) default 0.00")
    private double priceOneVolume;
    @Column(columnDefinition = "decimal(10,3) default 0.000")
    private double totalVolume;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "created_by")
    @Audited(targetAuditMode = RelationTargetAuditMode.NOT_AUDITED)
    private Employee createdBy;
    private String updatedBy;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id")
    @Audited(targetAuditMode = RelationTargetAuditMode.NOT_AUDITED)
    private Product product;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "custom_code_id")
    @Audited(targetAuditMode = RelationTargetAuditMode.NOT_AUDITED)
    private CustomCode customCode;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "warehouse_id")
    @NotAudited
    private Warehouse warehouse;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "client_id")
    @Audited(targetAuditMode = RelationTargetAuditMode.NOT_AUDITED)
    private Client client;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "provider_id")
    @Audited(targetAuditMode = RelationTargetAuditMode.NOT_AUDITED)
    private Provider provider;


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cargo_type_id")
    @Audited(targetAuditMode = RelationTargetAuditMode.NOT_AUDITED)
    private CargoType cargoType;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "tariff_id")
    @Audited(targetAuditMode = RelationTargetAuditMode.NOT_AUDITED)
    private Tariff tariff;
    @OneToMany(fetch = FetchType.LAZY, cascade = CascadeType.ALL, mappedBy = "incomeCargo")
    @NotAudited
    private List<Cargo> cargos = new ArrayList<>();

    @Builder(builderMethodName = "incomeCargoBuilder")
    public IncomeCargo(Long id, String syncId, boolean deleted, boolean archived, LocalDateTime createdDate, LocalDateTime updatedDate, Long syncDate,
                       double weightCargo, double lengthCargo, double widthCargo, double heightCargo, boolean groupCargo,
                       int qtyInGroup, String typeCalculation, double priceOne, double discount, double totalWeight,
                       double amount, double priceOneVolume, double totalVolume, Employee createdBy,
                       Product product, CustomCode customCode, Warehouse warehouse, Client client, Provider provider,
                       CargoType cargoType, Tariff tariff, List<Cargo> cargos) {
        this.id = id;
        this.syncId = syncId;
        this.deleted = deleted;
        this.archived = archived;
        this.createdDate = createdDate;
        this.updatedDate = updatedDate;
        this.syncDate = syncDate;
        this.weightCargo = weightCargo;
        this.lengthCargo = lengthCargo;
        this.widthCargo = widthCargo;
        this.heightCargo = heightCargo;
        this.groupCargo = groupCargo;
        this.qtyInGroup = qtyInGroup;
        this.typeCalculation = typeCalculation;
        this.priceOne = priceOne;
        this.discount = discount;
        this.totalWeight = totalWeight;
        this.amount = amount;
        this.priceOneVolume = priceOneVolume;
        this.totalVolume = totalVolume;
        this.createdBy = createdBy;
        this.product = product;
        this.customCode = customCode;
        this.warehouse = warehouse;
        this.client = client;
        this.provider = provider;
        this.cargoType = cargoType;
        this.tariff = tariff;
        cargos.forEach(this::addCargo);

    }

    public void addCargo(Cargo cargo) {
        this.cargos.add(cargo);
        cargo.setIncomeCargo(this);
    }

    public void removeCargo(Cargo cargo) {
        this.cargos.remove(cargo);
        cargo.setIncomeCargo(null);
    }

    @Override
    public String toString() {
        return "IncomeCargo{" +
                "syncId='" + syncId + '\'' +
                ", lengthCargo=" + lengthCargo +
                ", widthCargo=" + widthCargo +
                ", heightCargo=" + heightCargo +
                ", groupCargo=" + groupCargo +
                ", qtyInGroup=" + qtyInGroup +
                ", amount=" + amount +
                ", cargos=" + cargos +
                '}';
    }
}

class IncomeCargoToPersistListener {
    @PrePersist
    public void prePersist(IncomeCargo entity) {
        entity.setSyncDate(Instant.now().toEpochMilli());
    }

    @PreUpdate
    @PostUpdate
    public void preUpdate(IncomeCargo entity) {
        entity.setUpdatedDate(LocalDateTime.now());
        entity.setSyncDate(Instant.now().toEpochMilli());
    }

    @PreRemove
    @PostRemove
    public void preDelete(IncomeCargo entity) {
        entity.setSyncDate(Instant.now().toEpochMilli());
    }
}