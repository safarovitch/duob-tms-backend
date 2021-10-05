package tj.abad.duobtms.response;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Builder;
import lombok.Data;
import tj.abad.duobtms.database.model.MoneyUnit;
import tj.abad.duobtms.database.model.Status;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class OutcomeApplicationTransferWarehouseResponse {
    private Long id;
    @JsonFormat(pattern = "dd.MM.yyyy")
    private LocalDateTime createdDate;
    @JsonFormat(pattern = "dd.MM.yyyy")
    private LocalDateTime updatedDate;
    private String casherName;
    private String createdBy;
    private BigDecimal amount;
    private BigDecimal warehouseName;
    private MoneyUnit moneyUnit;
    private String images;
    private String description;
    private Status status;

    @Builder(builderMethodName = "outcomeApplicationTransferWarehouseResponseBuilder")
    public OutcomeApplicationTransferWarehouseResponse(Long id, LocalDateTime createdDate, LocalDateTime updatedDate,
                                                       String casherName, String createdBy, BigDecimal amount, BigDecimal warehouseName,
                                                       MoneyUnit moneyUnit, String images, String description, Status status) {
        this.id = id;
        this.createdDate = createdDate;
        this.updatedDate = updatedDate;
        this.casherName = casherName;
        this.createdBy = createdBy;
        this.amount = amount;
        this.warehouseName = warehouseName;
        this.moneyUnit = moneyUnit;
        this.images = images;
        this.description = description;
        this.status = status;
    }
}
