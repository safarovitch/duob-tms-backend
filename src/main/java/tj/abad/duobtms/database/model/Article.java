package tj.abad.duobtms.database.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.Where;

import javax.persistence.*;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "articles")
@SQLDelete(sql = "UPDATE income_articles SET deleted = true WHERE id=?")
@Where(clause = "deleted = false")
public class Article extends AbstractEntity {

    @Enumerated(EnumType.STRING)
    private ArticleType articleType;
    private String name;

    @Builder(builderMethodName = "ArticleBuilder")
    public Article(Long id, boolean deleted, LocalDateTime createdDate, LocalDateTime updatedDate,
                   ArticleType articleType, String name) {
        super(id, deleted, createdDate, updatedDate);
        this.articleType = articleType;
        this.name = name;
    }
}
