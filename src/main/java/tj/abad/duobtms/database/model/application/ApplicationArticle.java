package tj.abad.duobtms.database.model.application;

import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import tj.abad.duobtms.database.model.Article;
import tj.abad.duobtms.database.model.Employee;
import tj.abad.duobtms.database.model.MoneyUnit;
import tj.abad.duobtms.database.model.Warehouse;

import javax.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "application_articles")
public class ApplicationArticle extends Application{

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "article_id")
    private Article article;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "employee_id")
    private Employee employee;

    @Enumerated(EnumType.STRING)
    private ApplicationType type;

    @Builder(builderMethodName = "applicationArticleBuilder")
    public ApplicationArticle(Long id, boolean deleted, LocalDateTime createdDate, LocalDateTime updatedDate,
                              Employee createdBy, Warehouse inWarehouse, MoneyUnit actualMoneyUnit,
                              BigDecimal actualAmount, BigDecimal totalAmount, MoneyUnit convertMoneyUnit,
                              BigDecimal currency, BigDecimal convertAmount, ApplicationStatus status,
                              boolean adminApproval, String description, String images, Article article,
                              Employee employee, ApplicationType type) {
        super(id, deleted, createdDate, updatedDate, createdBy, inWarehouse, actualMoneyUnit, actualAmount, totalAmount, convertMoneyUnit, currency, convertAmount, status, adminApproval, description, images);
        this.article = article;
        this.employee = employee;
        this.type = type;
    }

}
