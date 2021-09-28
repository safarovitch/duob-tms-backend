package tj.abad.duobtms.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import tj.abad.duobtms.database.model.*;
import tj.abad.duobtms.database.repository.ArticleRepository;
import tj.abad.duobtms.dto.ArticleDto;
import tj.abad.duobtms.exception.DuplicateException;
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
    public ArticleDto income(ArticleDto articleDto) throws DuplicateException {
        try {
            var article = articleMapper.articleDtoToArticle(articleDto);
            article.setArticleType(ArticleType.INCOME);
            repository.save(article);
            return articleMapper.articleToArticleDto(article);
        } catch (DataIntegrityViolationException e) {
            throw new DuplicateException(null, null, articleDto.getName());
        }
    }

    @Override
    public ArticleDto outcome(ArticleDto articleDto) throws DuplicateException {
        try {
            var article = articleMapper.articleDtoToArticle(articleDto);
            article.setArticleType(ArticleType.OUTCOME);
            repository.save(article);
            return articleMapper.articleToArticleDto(article);
        } catch (DataIntegrityViolationException e) {
            throw new DuplicateException(null, null, articleDto.getName());
        }
    }

    @Override
    public Optional<ArticleDto> update(Long id, ArticleDto articleDto) throws DuplicateException {
        try {
            return repository.findById(id).map(art -> {
                repository.save(articleMapper.applyArticle(articleDto, art));
                return articleMapper.articleToArticleDto(art);
            });
        } catch (DataIntegrityViolationException e) {
            throw new DuplicateException(null, null, articleDto.getName());
        }
    }

    @Override
    public Optional<ArticleDto> getById(Long id) {
        return repository.findById(id).map(articleMapper::articleToArticleDto);
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }

    @Override
    public Page<ArticleDto> getAll(GetAllRequestParams requestParams) {
        var result = repository.findAll((Specification<Article>)
                (root, cq, cb) -> cb.equal(cb.upper(root.get(Article_.ARTICLE_TYPE)),  ArticleType.valueOf(requestParams.getType().toUpperCase())), requestParams.page());
        return result.map(articleMapper::articleToArticleDto);
    }

    @Override
    public List<ArticleDto> getAll(ArticleType type) {
        var result = repository.findAll();
        if (type == ArticleType.INCOME)
            return result.stream().filter(it -> it.getArticleType() == ArticleType.INCOME).map(articleMapper::articleToArticleDto).collect(Collectors.toList());
        else
            return result.stream().filter(it -> it.getArticleType() == ArticleType.OUTCOME).map(articleMapper::articleToArticleDto).collect(Collectors.toList());
    }
}
