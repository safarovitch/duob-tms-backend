package tj.abad.duobtms.database.model;

import lombok.*;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.Where;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "income_articles")
@SQLDelete(sql = "UPDATE income_articles SET deleted = true WHERE id=?")
@Where(clause = "deleted = false")
public class IncomeArticle extends AbstractEntity{

    @Column(unique = true)
    private String name;

    @Builder(builderMethodName = "IncomeArticleBuilder")
    public IncomeArticle(Long id, boolean deleted, LocalDateTime createdDate, LocalDateTime updatedDate, String name) {
        super(id, deleted, createdDate, updatedDate);
        this.name = name;
    }
}
