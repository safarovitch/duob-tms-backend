package tj.abad.duobtms.service;

import org.springframework.data.domain.Page;
import tj.abad.duobtms.database.model.Article;
import tj.abad.duobtms.database.model.ArticleType;
import tj.abad.duobtms.dto.ArticleDto;
import tj.abad.duobtms.exception.DuplicateException;
import tj.abad.duobtms.request.GetAllRequestParams;

import java.util.List;
import java.util.Optional;

public interface ArticleService {

    ArticleDto income(ArticleDto articleDto) throws DuplicateException;

    ArticleDto outcome(ArticleDto articleDto) throws DuplicateException;

    Optional<ArticleDto> update(Long id, ArticleDto articleDto) throws DuplicateException;

    Optional<ArticleDto> getById(Long id);

    void delete(Long id);

    Page<ArticleDto> getAll(GetAllRequestParams requestParams);

    List<ArticleDto> getAll(ArticleType type);
}
