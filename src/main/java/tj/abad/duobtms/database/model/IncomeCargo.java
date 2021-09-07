package tj.abad.duobtms.database.model;

import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;
import java.time.Instant;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;

@NoArgsConstructor
@Getter
@Setter
@EntityListeners(IncomeCargoToPersistListener.class)
@Entity
@Table(name = "income_cargos")
public class IncomeCargo {
    @Id
    @GenericGenerator(name = "uuid2", strategy = "uuid2")
    @GeneratedValue(strategy = GenerationType.IDENTITY, generator = "uuid2")
    @Column(length = 36, nullable = false, updatable = false)
    private String id;
    private boolean deleted = Boolean.FALSE;
    private LocalDateTime createdDate;
    private LocalDateTime updatedDate;
    private Long syncDate;
    private double cWeight;
    private double cLength;
    private double cWidth;
    private double cHeight;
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

    @OneToMany(cascade = CascadeType.ALL, mappedBy = "incomeCargo")
    private List<Cargo> cargos;

    public IncomeCargo(String id, boolean deleted, LocalDateTime createdDate, LocalDateTime updatedDate,
                       Long syncDate, double cWeight, double cLength, double cWidth, double cHeight, boolean groupCargo,
                       int qtyInGroup, String typeCalculation, double priceOne, double totalWeight, double amount,
                       double priceOneVolume, double totalVolume, User createdBy, Product product,
                       CustomCode customCode, Warehouse warehouse, User client, Provider provider,
                       CargoType cargoType, Tariff tariff) {
        this.id = id;
        this.deleted = deleted;
        this.createdDate = createdDate;
        this.updatedDate = updatedDate;
        this.syncDate = syncDate;
        this.cWeight = cWeight;
        this.cLength = cLength;
        this.cWidth = cWidth;
        this.cHeight = cHeight;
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
    }

    @Builder(builderMethodName = "incomeCargoBuilder")


    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        IncomeCargo that = (IncomeCargo) o;
        return Double.compare(that.cWeight, cWeight) == 0 && Double.compare(that.cLength, cLength) == 0
                && Double.compare(that.cWidth, cWidth) == 0 && Double.compare(that.cHeight, cHeight) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), cWeight, cLength, cWidth, cHeight);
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