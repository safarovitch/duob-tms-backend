package tj.abad.duobtms.database.model;

import lombok.*;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;
import java.time.Instant;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@NoArgsConstructor
@Getter
@Setter
@EntityListeners(IncomeCargoToPersistListener.class)
@Entity
@Table(name = "income_cargos")
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class IncomeCargo {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    @EqualsAndHashCode.Include
    private String syncId;
    private boolean deleted = Boolean.FALSE;
    private LocalDateTime createdDate;
    private LocalDateTime updatedDate;
    @EqualsAndHashCode.Include
    private Long syncDate;
    private double wightCargo;
    private double lengthCargo;
    private double widthCargo;
    private double heightCargo;
    private boolean groupCargo;
    private int qtyInGroup;
    private String typeCalculation;
    private double priceOne;
    private double totalWeight;
    private double amount;
    private double priceOneVolume;
    private double totalVolume;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "createdBy")
    private User createdBy;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id")
    private Product product;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "custom_code_id")
    private CustomCode customCode;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "warehouse_id")
    private Warehouse warehouse;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "client_id")
    private User client;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "provider_id")
    private Provider provider;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cargo_type_id")
    private CargoType cargoType;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "tariff_id")
    private Tariff tariff;

    @OneToMany(fetch = FetchType.LAZY, cascade = CascadeType.ALL, mappedBy = "incomeCargo")
    private List<Cargo> cargos = new ArrayList<>();

    @Builder(builderMethodName = "incomeCargoBuilder")
    public IncomeCargo(Long id, String syncId, boolean deleted, LocalDateTime createdDate, LocalDateTime updatedDate, Long syncDate,
                       double wightCargo, double lengthCargo, double widthCargo, double heightCargo, boolean groupCargo,
                       int qtyInGroup, String typeCalculation, double priceOne, double totalWeight, double amount,
                       double priceOneVolume, double totalVolume, User createdBy, Product product, CustomCode customCode,
                       Warehouse warehouse, User client, Provider provider, CargoType cargoType,
                       Tariff tariff, List<Cargo> cargos) {
        this.id = id;
        this.syncId = syncId;
        this.deleted = deleted;
        this.createdDate = createdDate;
        this.updatedDate = updatedDate;
        this.syncDate = syncDate;
        this.wightCargo = wightCargo;
        this.lengthCargo = lengthCargo;
        this.widthCargo = widthCargo;
        this.heightCargo = heightCargo;
        this.groupCargo = groupCargo;
        this.qtyInGroup = qtyInGroup;
        this.typeCalculation = typeCalculation;
        this.priceOne = priceOne;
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
//        this.cargos = cargos;
        cargos.forEach(this::addCargo);
//        this.cargos = cargos.stream().map(e -> {
//            e.setIncomeCargo(this);
//            return e;
//        }).collect(Collectors.toList());
    }

    public void addCargo(Cargo cargo) {
        this.cargos.add(cargo);
        cargo.setIncomeCargo(this);
    }

    public void removeCargo(Cargo cargo) {
        this.cargos.remove(cargo);
        cargo.setIncomeCargo(null);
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
        entity.setSyncDate(Instant.now().toEpochMilli());
    }

    @PreRemove
    @PostRemove
    public void preDelete(IncomeCargo entity) {
        entity.setSyncDate(Instant.now().toEpochMilli());
    }
}