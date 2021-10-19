package tj.abad.duobtms.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import tj.abad.duobtms.database.model.Trailer;
import tj.abad.duobtms.database.projection.TrailerOptionProjection;
import tj.abad.duobtms.exception.DuplicateException;
import tj.abad.duobtms.request.GetAllRequestParams;
import tj.abad.duobtms.service.TrailerService;

import java.net.URI;
import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/trailers")
public class TrailerController {

    private final TrailerService trailerService;

    @PostMapping("")
    public ResponseEntity<Trailer> create(@RequestBody Trailer trailerRequest) throws DuplicateException {
        var trailer = trailerService.create(trailerRequest);

        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(trailer.getId())
                .toUri();

        return ResponseEntity.created(location).body(trailer);
    }

    @PutMapping("/{id}")
    public ResponseEntity update(@PathVariable Long id, @RequestBody Trailer trailer) throws DuplicateException {
        return ResponseEntity.of(trailerService.update(id, trailer));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Trailer> getById(@PathVariable Long id) {
        return ResponseEntity.of(trailerService.getById(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity delete(@PathVariable Long id) {
        trailerService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("")
    public ResponseEntity<Page<Trailer>> getAll(GetAllRequestParams requestParams) {
        return ResponseEntity.ok(trailerService.getAll(requestParams));
    }

    @GetMapping("/all")
    public ResponseEntity<List<TrailerOptionProjection>> getALL() {
        return ResponseEntity.ok(trailerService.getAll());
    }
}
