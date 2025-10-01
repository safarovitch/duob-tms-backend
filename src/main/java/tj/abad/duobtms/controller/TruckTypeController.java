package tj.abad.duobtms.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import tj.abad.duobtms.database.model.TruckType;
import tj.abad.duobtms.exception.ConflictToDeleteException;
import tj.abad.duobtms.request.GetAllRequestParams;
import tj.abad.duobtms.service.TruckTypeService;

import java.net.URI;

@RequiredArgsConstructor
@RestController
@RequestMapping("truck-types")
public class TruckTypeController {

    private final TruckTypeService service;

    @PostMapping("")
    public ResponseEntity create(@RequestBody TruckType truckType) {
        var type = service.create(truckType);

        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(type.getId())
                .toUri();

        return ResponseEntity.created(location).body(type);
    }

    @PutMapping("/{id}")
    public ResponseEntity update(@PathVariable Long id, @RequestBody TruckType truckType) {
        return ResponseEntity.of(service.update(id, truckType));
    }

    @DeleteMapping("{id}")
    public ResponseEntity delete(@PathVariable Long id) throws ConflictToDeleteException {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}")
    public ResponseEntity getById(@PathVariable Long id) {
        return ResponseEntity.of(service.getById(id));
    }

    @GetMapping("")
    public ResponseEntity<Page<TruckType>> getAll(GetAllRequestParams requestParams) {
        return ResponseEntity.ok(service.getAll(requestParams));
    }

    @GetMapping("/all")
    public ResponseEntity getAll() {
        return ResponseEntity.ok(service.getAll());
    }
}
