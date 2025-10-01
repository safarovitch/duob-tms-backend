package tj.abad.duobtms.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import tj.abad.duobtms.database.model.Article;
import tj.abad.duobtms.dto.ArticleDto;

@Mapper(componentModel = "spring")
public interface ArticleMapper {

    ArticleDto toDto(Article article);

    Article toEntity(ArticleDto articleDto);

    Article apply(ArticleDto articleDto, @MappingTarget Article article);

}
