package tj.abad.duobtms.response;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import tj.abad.duobtms.database.model.application.ApplicationStatus;
import tj.abad.duobtms.dto.ArticleDto;
import tj.abad.duobtms.dto.EmployeeOptionDto;
import tj.abad.duobtms.response.application.ApplicationResponse;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
public class ApplicationArticleInResponse extends ApplicationResponse {
    private Long id;
    @JsonFormat(pattern = "dd.MM.yyyy")
    private LocalDateTime createdDate;
    @JsonFormat(pattern = "dd.MM.yyyy")
    private LocalDateTime updatedDate;
    private EmployeeOptionDto createdBy;
    private ArticleDto article;
    private String cashierName;
    private ApplicationStatus status;
    private boolean adminApproval;
    private String description;

    @Builder(builderMethodName = "applicationArticleInResponseBuilder")
    public ApplicationArticleInResponse(Long id, LocalDateTime createdDate, LocalDateTime updatedDate, String cashierName,
                                        EmployeeOptionDto createdBy, ArticleDto article,
                                        ApplicationStatus status, boolean adminApproval, String description) {
        this.id = id;
        this.createdDate = createdDate;
        this.updatedDate = updatedDate;
        this.cashierName = cashierName;
        this.createdBy = createdBy;
        this.article = article;
        this.status = status;
        this.adminApproval = adminApproval;
        this.description = description;
    }
}
