package tj.abad.duobtms.dto;

import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
public class ArticleDto extends AbstractDto {

    private String name;

    @Builder(builderMethodName = "articleBuilder")
    public ArticleDto(Long id, LocalDateTime createdDate, LocalDateTime updatedDate, String name) {
        super(id, createdDate, updatedDate);
        this.name = name;
    }
}
