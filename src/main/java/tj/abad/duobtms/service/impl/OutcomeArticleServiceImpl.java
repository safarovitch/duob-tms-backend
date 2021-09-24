package tj.abad.duobtms.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import tj.abad.duobtms.database.model.OutcomeArticle;
import tj.abad.duobtms.database.repository.OutcomeArticleRepository;
import tj.abad.duobtms.exception.DuplicateException;
import tj.abad.duobtms.request.GetAllRequestParams;
import tj.abad.duobtms.service.OutcomeArticleService;

import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
@Service
public class OutcomeArticleServiceImpl implements OutcomeArticleService {

    private final OutcomeArticleRepository repository;

    @Override
    public OutcomeArticle create(OutcomeArticle outcomeArticle) throws DuplicateException {
        try {
            repository.save(outcomeArticle);
            return outcomeArticle;
        } catch (DataIntegrityViolationException e) {
            throw new DuplicateException(null, null, outcomeArticle.getName());
        }
    }

    @Override
    public Optional<OutcomeArticle> update(Long id, OutcomeArticle outcomeArticle) throws DuplicateException {
        try {
            return repository.findById(id).map(article -> {
                article.setName(outcomeArticle.getName());
                return article;
            });
        } catch (DataIntegrityViolationException e) {
            throw new DuplicateException(null, null, outcomeArticle.getName());
        }
    }

    @Override
    public Optional<OutcomeArticle> getById(Long id) {
        return repository.findById(id);
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }

    @Override
    public List<OutcomeArticle> getAll() {
        return repository.findAll();
    }

    @Override
    public Page<OutcomeArticle> getAll(GetAllRequestParams requestParams) {
        return repository.findAll(requestParams.page());
    }
}
