package tj.abad.duobtms.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import tj.abad.duobtms.database.model.IncomeArticle;
import tj.abad.duobtms.database.repository.IncomeArticleRepository;
import tj.abad.duobtms.exception.DuplicateException;
import tj.abad.duobtms.request.GetAllRequestParams;
import tj.abad.duobtms.service.IncomeArticleService;

import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
@Service
public class IncomeArticleServiceImpl implements IncomeArticleService {

    private final IncomeArticleRepository repository;

    @Override
    public IncomeArticle create(IncomeArticle incomeArticle) throws DuplicateException {
        try {
            repository.save(incomeArticle);
            return incomeArticle;
        } catch (DataIntegrityViolationException e) {
            throw new DuplicateException(null, null, incomeArticle.getName());
        }
    }

    @Override
    public Optional<IncomeArticle> update(Long id, IncomeArticle incomeArticle) throws DuplicateException {
        try {
            return repository.findById(id).map(article -> {
                article.setName(incomeArticle.getName());
                return article;
            });
        } catch (DataIntegrityViolationException e) {
            throw new DuplicateException(null, null, incomeArticle.getName());
        }
    }

    @Override
    public Optional<IncomeArticle> getById(Long id) {
        return repository.findById(id);
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }

    @Override
    public List<IncomeArticle> getAll() {
        return repository.findAll();
    }

    @Override
    public Page<IncomeArticle> getAll(GetAllRequestParams requestParams) {
        return repository.findAll(requestParams.page());
    }
}
