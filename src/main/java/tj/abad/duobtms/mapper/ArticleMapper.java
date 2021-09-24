package tj.abad.duobtms.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import tj.abad.duobtms.database.model.Article;
import tj.abad.duobtms.dto.ArticleDto;

@Mapper(componentModel = "spring")
public interface ArticleMapper {

    ArticleDto articleToArticleDto(Article article);

    Article articleDtoToArticle(ArticleDto articleDto);

    Article applyArticle(ArticleDto articleDto, @MappingTarget Article article);

}
