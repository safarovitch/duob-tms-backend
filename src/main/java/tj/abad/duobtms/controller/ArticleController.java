package tj.abad.duobtms.controller;

import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import tj.abad.duobtms.database.model.ArticleType;
import tj.abad.duobtms.dto.ArticleDto;
import tj.abad.duobtms.exception.DuplicateException;
import tj.abad.duobtms.request.GetAllRequestParams;
import tj.abad.duobtms.service.ArticleService;

import java.net.URI;
import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("articles")
public class ArticleController {

    private final ArticleService service;

    @PostMapping("/income")
    public ResponseEntity income(@RequestBody ArticleDto articleDto) throws DuplicateException {
        var article = service.income(articleDto);

        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(article.getId())
                .toUri();

        return ResponseEntity.created(location).body(article);
    }

    @PostMapping("/outcome")
    public ResponseEntity outcome(@RequestBody ArticleDto articleDto) throws DuplicateException {
        var article = service.outcome(articleDto);

        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(article.getId())
                .toUri();

        return ResponseEntity.created(location).body(article);
    }

    @PutMapping("{id}")
    public ResponseEntity update(@PathVariable Long id, @RequestBody ArticleDto articleDto) throws DuplicateException {
        return ResponseEntity.of(service.update(id, articleDto));
    }

    @GetMapping("{id}")
    public ResponseEntity getById(@PathVariable Long id) {
        return ResponseEntity.of(service.getById(id));
    }

    @DeleteMapping("{id}")
    public ResponseEntity delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("")
    public ResponseEntity<Page<ArticleDto>> getAll(GetAllRequestParams requestParams) {
        return ResponseEntity.ok(service.getAll(requestParams));
    }

    @GetMapping("/all/{type}")
    public ResponseEntity<List<ArticleDto>> getAll(@PathVariable ArticleType type) {
        return ResponseEntity.ok(service.getAll(type));
    }
}
