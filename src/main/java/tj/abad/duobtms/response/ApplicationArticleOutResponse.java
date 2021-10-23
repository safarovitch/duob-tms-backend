package tj.abad.duobtms.response;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import tj.abad.duobtms.database.model.application.ApplicationStatus;
import tj.abad.duobtms.dto.EmployeeOptionDto;
import tj.abad.duobtms.response.application.ApplicationResponse;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
public class ApplicationArticleOutResponse extends ApplicationResponse {
    private Long id;
    @JsonFormat(pattern = "dd.MM.yyyy")
    private LocalDateTime createdDate;
    @JsonFormat(pattern = "dd.MM.yyyy")
    private LocalDateTime updatedDate;
    private String cashierName;
    private EmployeeOptionDto employee;
    private EmployeeOptionDto createdBy;
    private String articleName;
    private String description;
    private ApplicationStatus status;
    private boolean adminApproval;

    @Builder(builderMethodName = "applicationArticleOutResponseBuilder")
    public ApplicationArticleOutResponse(Long id, LocalDateTime createdDate, LocalDateTime updatedDate, String cashierName,
                                         EmployeeOptionDto employee, EmployeeOptionDto createdBy, String articleName,
                                         String description, ApplicationStatus status, boolean adminApproval) {
        this.id = id;
        this.createdDate = createdDate;
        this.updatedDate = updatedDate;
        this.cashierName = cashierName;
        this.employee = employee;
        this.createdBy = createdBy;
        this.articleName = articleName;
        this.description = description;
        this.status = status;
        this.adminApproval = adminApproval;
    }
}
