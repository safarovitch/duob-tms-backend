package tj.abad.duobtms.database.model;

import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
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
@Table(name = "outcome_articles")
@SQLDelete(sql = "UPDATE outcome_articles SET deleted = true WHERE id=?")
@Where(clause = "deleted = false")
public class OutcomeArticle extends AbstractEntity{

    @Column(unique = true)
    private String name;

    @Builder(builderMethodName = "OutcomeArticleBuilder")
    public OutcomeArticle(Long id, boolean deleted, LocalDateTime createdDate, LocalDateTime updatedDate, String name) {
        super(id, deleted, createdDate, updatedDate);
        this.name = name;
    }
}
