package tj.abad.duobtms.response;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Builder;
import lombok.Data;
import tj.abad.duobtms.database.model.application.ApplicationStatus;
import tj.abad.duobtms.dto.EmployeeOptionDto;

import java.time.LocalDateTime;

@Data
public class ApplicationMoneyTransferResponse {
    private Long id;
    @JsonFormat(pattern = "dd.MM.yyyy")
    private LocalDateTime createdDate;
    @JsonFormat(pattern = "dd.MM.yyyy")
    private LocalDateTime updatedDate;
    //    private EmployeeOptionDto fromCashier;
//    private String toCashierName;
    private EmployeeOptionDto createdBy;
    //    private WarehouseOptionDto toWarehouse;
    private String images;
    private String description;
    private ApplicationStatus status;
    private boolean adminApproval;

    @Builder(builderMethodName = "applicationMoneyTransferResponseBuilder")
    public ApplicationMoneyTransferResponse(Long id, LocalDateTime createdDate, LocalDateTime updatedDate,
                                            EmployeeOptionDto createdBy, String images, String description,
                                            ApplicationStatus status, boolean adminApproval) {
        this.id = id;
        this.createdDate = createdDate;
        this.updatedDate = updatedDate;
        this.createdBy = createdBy;
        this.images = images;
        this.description = description;
        this.status = status;
        this.adminApproval = adminApproval;
    }
}
