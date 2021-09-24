package tj.abad.duobtms.service;

import org.springframework.data.domain.Page;
import tj.abad.duobtms.database.model.IncomeArticle;
import tj.abad.duobtms.exception.DuplicateException;
import tj.abad.duobtms.request.GetAllRequestParams;

import java.util.List;
import java.util.Optional;

public interface IncomeArticleService {

    IncomeArticle create(IncomeArticle incomeArticle) throws DuplicateException;

    Optional<IncomeArticle> update(Long id, IncomeArticle incomeArticle) throws DuplicateException;

    Optional<IncomeArticle> getById(Long id);

    void delete(Long id);

    List<IncomeArticle> getAll();

    Page<IncomeArticle> getAll(GetAllRequestParams requestParams);
}
