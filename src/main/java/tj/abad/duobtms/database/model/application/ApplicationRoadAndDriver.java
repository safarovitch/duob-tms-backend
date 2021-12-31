package tj.abad.duobtms.database.model.application;

import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import tj.abad.duobtms.database.model.Employee;
import tj.abad.duobtms.database.model.MoneyUnit;
import tj.abad.duobtms.database.model.Road;
import tj.abad.duobtms.database.model.Warehouse;

import javax.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "application_roads_and_drivers")
public class ApplicationRoadAndDriver extends Application {
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "road_id")
    Road road;
    @Enumerated(EnumType.STRING)
    ApplicationType type;
    @Column(columnDefinition = "numeric(10,2)")
    BigDecimal balanceTjs;
    @Column(columnDefinition = "numeric(10,2)")
    BigDecimal balanceUsd;

    @Builder(builderMethodName = "applicationRoadAndDriverBuilder")
    public ApplicationRoadAndDriver(Long id, boolean deleted, LocalDateTime createdDate, LocalDateTime updatedDate,
                                    Employee createdBy, Warehouse inWarehouse, MoneyUnit actualMoneyUnit,
                                    BigDecimal actualAmount, BigDecimal totalAmount, MoneyUnit convertMoneyUnit,
                                    BigDecimal currency, BigDecimal convertAmount, ApplicationStatus status,
                                    boolean adminApproval, String description, String images, Road road,
                                    ApplicationType type, BigDecimal balanceTjs, BigDecimal balanceUsd) {
        super(id, deleted, createdDate, updatedDate, createdBy, inWarehouse, actualMoneyUnit, actualAmount, totalAmount, convertMoneyUnit, currency, convertAmount, status, adminApproval, description, images);
        this.road = road;
        this.type = type;
        this.balanceTjs = balanceTjs;
        this.balanceUsd = balanceUsd;
    }
}
