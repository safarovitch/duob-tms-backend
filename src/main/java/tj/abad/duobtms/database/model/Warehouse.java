package tj.abad.duobtms.database.model;

import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.Where;
import tj.abad.duobtms.database.model.application.Application;

import javax.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "warehouses")
@SQLDelete(sql = "UPDATE warehouses SET deleted = true  WHERE id=?")
@Where(clause = "deleted = false")
public class Warehouse extends AbstractEntity {
    @Column(unique = true)
    private String name;
    @Column(columnDefinition = "numeric(12, 2) default 0.00")
    private BigDecimal fuelBalance;

    @Column(columnDefinition = "numeric(12, 2) default 0.00")
    private BigDecimal moneyBalanceTJS;
    @Column(columnDefinition = "numeric(12, 2) default 0.00")
    private BigDecimal moneyBalanceRUB;
    @Column(columnDefinition = "numeric(12, 2) default 0.00")
    private BigDecimal moneyBalanceUSD;

    @Column(columnDefinition = "numeric(12, 2) default 0.00")
    private BigDecimal moneyBalanceCNY;

    @Column(columnDefinition = "numeric(12, 2) default 0.00")
    private BigDecimal secondaryMoneyBalance;

    @Enumerated(EnumType.STRING)
    private MoneyUnit secondaryMoneyUnit;

    private boolean destination;

    @OneToMany(mappedBy = "warehouse")
    private List<Employee> employees = new ArrayList<>();

    @OneToMany(mappedBy = "inWarehouse")
    private List<Application> applications = new ArrayList<>();

    @OneToMany(mappedBy = "warehouse")
    private List<IncomeCargo> incomeCargos = new ArrayList<>();

    @OneToMany(mappedBy = "warehouse")
    private List<Cargo> cargos = new ArrayList<>();

    @OneToMany(mappedBy = "warehouse")
    private List<Tariff> tariffs = new ArrayList<>();

    @Builder(builderMethodName = "warehouseBuilder")
    public Warehouse(Long id, boolean deleted, LocalDateTime createdDate, LocalDateTime updatedDate, String name,
                     BigDecimal fuelBalance, BigDecimal moneyBalanceTJS, BigDecimal moneyBalanceRUB,
                     BigDecimal moneyBalanceUSD, BigDecimal moneyBalanceCNY, BigDecimal secondaryMoneyBalance,
                     MoneyUnit secondaryMoneyUnit, boolean destination) {
        super(id, deleted, createdDate, updatedDate);
        this.name = name;
        this.fuelBalance = fuelBalance;
        this.moneyBalanceTJS = moneyBalanceTJS;
        this.moneyBalanceRUB = moneyBalanceRUB;
        this.moneyBalanceUSD = moneyBalanceUSD;
        this.moneyBalanceCNY = moneyBalanceCNY;
        this.secondaryMoneyBalance = secondaryMoneyBalance;
        this.secondaryMoneyUnit = secondaryMoneyUnit;
        this.destination = destination;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        return super.equals(o);
    }

    @Override
    public int hashCode() {
        return super.hashCode();
    }
}
