package tj.abad.duobtms.database.model;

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
@Table(name = "articles", uniqueConstraints = @UniqueConstraint(name = "uk_article_name_type", columnNames = {"name","article_type"}))
@SQLDelete(sql = "UPDATE articles SET deleted = true WHERE id=?")
@Where(clause = "deleted = false")
public class Article extends AbstractEntity {
    @Column(name = "article_type")
    @Enumerated(EnumType.STRING)
    private ArticleType articleType;
    private String name;

    @Builder(builderMethodName = "articleBuilder")
    public Article(Long id, boolean deleted, LocalDateTime createdDate, LocalDateTime updatedDate,
                   ArticleType articleType, String name) {
        super(id, deleted, createdDate, updatedDate);
        this.articleType = articleType;
        this.name = name;
    }
}
