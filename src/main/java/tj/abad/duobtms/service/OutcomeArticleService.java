package tj.abad.duobtms.service;

import org.springframework.data.domain.Page;
import tj.abad.duobtms.database.model.OutcomeArticle;
import tj.abad.duobtms.exception.DuplicateException;
import tj.abad.duobtms.request.GetAllRequestParams;

import java.util.List;
import java.util.Optional;

public interface OutcomeArticleService {

    OutcomeArticle create(OutcomeArticle outcomeArticle) throws DuplicateException;

    Optional<OutcomeArticle> update(Long id, OutcomeArticle outcomeArticle) throws DuplicateException;

    Optional<OutcomeArticle> getById(Long id);

    void delete(Long id);

    List<OutcomeArticle> getAll();

    Page<OutcomeArticle> getAll(GetAllRequestParams requestParams);
}
