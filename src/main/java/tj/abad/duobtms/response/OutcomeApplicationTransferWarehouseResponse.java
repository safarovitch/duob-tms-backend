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
    private String fromCasherName;
    private String toCasherName;
    private String createdBy;
    private BigDecimal amount;
    private BigDecimal fromWarehouseName;
    private BigDecimal toWarehouseName;
    private MoneyUnit moneyUnit;
    private String images;
    private String description;
    private Status status;

    @Builder(builderMethodName = "outcomeApplicationTransferWarehouseResponseBuilder")
    public OutcomeApplicationTransferWarehouseResponse(Long id, LocalDateTime createdDate, LocalDateTime updatedDate,
                                                       String fromCasherName, String toCasherName, String createdBy,
                                                       BigDecimal amount, BigDecimal fromWarehouseName, BigDecimal toWarehouseName,
                                                       MoneyUnit moneyUnit, String images, String description, Status status) {
        this.id = id;
        this.createdDate = createdDate;
        this.updatedDate = updatedDate;
        this.fromCasherName = fromCasherName;
        this.toCasherName = toCasherName;
        this.createdBy = createdBy;
        this.amount = amount;
        this.fromWarehouseName = fromWarehouseName;
        this.toWarehouseName = toWarehouseName;
        this.moneyUnit = moneyUnit;
        this.images = images;
        this.description = description;
        this.status = status;
    }
}
