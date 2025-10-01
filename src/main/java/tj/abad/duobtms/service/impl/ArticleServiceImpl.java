package tj.abad.duobtms.service.impl;

import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import tj.abad.duobtms.database.model.Article;
import tj.abad.duobtms.database.model.ArticleType;
import tj.abad.duobtms.database.model.Article_;
import tj.abad.duobtms.database.repository.ArticleRepository;
import tj.abad.duobtms.dto.ArticleDto;
import tj.abad.duobtms.mapper.ArticleMapper;
import tj.abad.duobtms.request.GetAllRequestParams;
import tj.abad.duobtms.service.ArticleService;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@Service
public class ArticleServiceImpl implements ArticleService {

    private final ArticleRepository repository;
    private final ArticleMapper articleMapper;

    @Override
    public ArticleDto create(String type, ArticleDto articleDto) throws DuplicateKeyException {

        var article = articleMapper.toEntity(articleDto);
        article.setArticleType(ArticleType.getByName(type));
        try {
            repository.save(article);
        } catch (DataIntegrityViolationException e) {
            throw new DuplicateKeyException(StringUtils.capitalize(articleDto.getName()));
        }
        return articleMapper.toDto(article);
    }

    @Override
    public Optional<ArticleDto> update(Long id, ArticleDto articleDto) throws DuplicateKeyException {
        try {
            return repository.findById(id).map(art -> {
                repository.save(articleMapper.apply(articleDto, art));
                return articleMapper.toDto(art);
            });
        } catch (DataIntegrityViolationException e) {
            throw new DuplicateKeyException(StringUtils.capitalize(articleDto.getName()));
        }
    }

    @Override
    public Optional<ArticleDto> getById(Long id) {
        return repository.findById(id).map(articleMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }

    @Override
    public Page<ArticleDto> getAll(GetAllRequestParams requestParams) {
        var result = repository.findAll((Specification<Article>)
                (root, cq, cb) -> cb.equal(cb.upper(root.get(Article_.ARTICLE_TYPE)), ArticleType.valueOf(requestParams.getType().toUpperCase())), requestParams.page());
        return result.map(articleMapper::toDto);
    }

    @Override
    public List<ArticleDto> getAll(ArticleType type) {
        var result = repository.findAll();
        if (type == ArticleType.INCOME)
            return result.stream().filter(it -> it.getArticleType() == ArticleType.INCOME).map(articleMapper::toDto).collect(Collectors.toList());
        else
            return result.stream().filter(it -> it.getArticleType() == ArticleType.OUTCOME).map(articleMapper::toDto).collect(Collectors.toList());
    }
}
