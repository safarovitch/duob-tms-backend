package tj.abad.duobtms.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import tj.abad.duobtms.database.model.Driver;
import tj.abad.duobtms.database.projection.DriverOptionProjection;
import tj.abad.duobtms.exception.DuplicateException;
import tj.abad.duobtms.request.GetAllRequestParams;
import tj.abad.duobtms.service.DriverService;

import javax.validation.Valid;
import java.net.URI;
import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/drivers")
public class DriverController {

    private final DriverService driverService;

    @PostMapping("")
    public ResponseEntity create(@Valid @RequestBody Driver driver) throws DuplicateException {
        var saved = driverService.create(driver);

        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(saved.getId())
                .toUri();
        return ResponseEntity.created(location).body(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity update(@PathVariable Long id, @Valid @RequestBody Driver driver) throws DuplicateException {
        return ResponseEntity.of(driverService.update(id, driver));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity delete(@PathVariable Long id) {
        driverService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}")
    public ResponseEntity getById(@PathVariable Long id) {
        return ResponseEntity.of(driverService.getById(id));
    }

    @GetMapping("")
    public ResponseEntity<Page<Driver>> getAll(GetAllRequestParams requestParams) {
        var drivers = driverService.getAll(requestParams);
        return ResponseEntity.ok(drivers);
    }

    @GetMapping("/all")
    public ResponseEntity<List<DriverOptionProjection>> getAll() {
        return ResponseEntity.ok(driverService.getAll());
    }
}
