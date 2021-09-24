package tj.abad.duobtms.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import tj.abad.duobtms.database.model.OutcomeArticle;
import tj.abad.duobtms.exception.DuplicateException;
import tj.abad.duobtms.request.GetAllRequestParams;
import tj.abad.duobtms.service.OutcomeArticleService;

import java.net.URI;
import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("outcome-articles")
public class OutcomeArticleController {

    private final OutcomeArticleService service;

    @PostMapping("")
    public ResponseEntity create(@RequestBody OutcomeArticle outcomeArticle) throws DuplicateException {
        var article = service.create(outcomeArticle);

        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(article.getId())
                .toUri();

        return ResponseEntity.created(location).body(article);
    }

    @PutMapping("/{id}")
    public ResponseEntity update(@PathVariable Long id, @RequestBody OutcomeArticle outcomeArticle) throws DuplicateException {
        return ResponseEntity.of(service.update(id, outcomeArticle));
    }

    @GetMapping("/{id}")
    public ResponseEntity getById(@PathVariable Long id) {
        return ResponseEntity.of(service.getById(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("")
    public ResponseEntity<Page<OutcomeArticle>> getAll(GetAllRequestParams requestParams) {
        return ResponseEntity.ok(service.getAll(requestParams));
    }

    @GetMapping("/all")
    public ResponseEntity<List<OutcomeArticle>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }
}
