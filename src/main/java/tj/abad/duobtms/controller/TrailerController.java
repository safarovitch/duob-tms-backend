package tj.abad.duobtms.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import tj.abad.duobtms.database.model.Trailer;
import tj.abad.duobtms.database.projection.TrailerOptionProjection;
import tj.abad.duobtms.request.GetAllRequestParams;
import tj.abad.duobtms.service.TrailerService;

import javax.validation.Valid;
import java.net.URI;
import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/trailers")
public class TrailerController {

    private final TrailerService service;

    @PostMapping("")
    public ResponseEntity<Trailer> create(@Valid @RequestBody Trailer trailerRequest) {
        var trailer = service.create(trailerRequest);

        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(trailer.getId())
                .toUri();

        return ResponseEntity.created(location).body(trailer);
    }

    @PutMapping("/{id}")
    public ResponseEntity update(@PathVariable Long id, @Valid @RequestBody Trailer trailer) {
        return ResponseEntity.of(service.update(id, trailer));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Trailer> getById(@PathVariable Long id) {
        return ResponseEntity.of(service.getById(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("")
    public ResponseEntity<Page<Trailer>> getAll(GetAllRequestParams requestParams) {
        return ResponseEntity.ok(service.getAll(requestParams));
    }

    @GetMapping("/all")
    public ResponseEntity<List<TrailerOptionProjection>> getALL() {
        return ResponseEntity.ok(service.getAll());
    }
}
