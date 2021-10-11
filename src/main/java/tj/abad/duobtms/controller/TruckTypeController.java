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
import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("truck-types")
public class TruckTypeController {

    private final TruckTypeService truckTypeService;

    @PostMapping("")
    public ResponseEntity create(@RequestBody TruckType truckType) {
        var type = truckTypeService.create(truckType);

        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(type.getId())
                .toUri();

        return ResponseEntity.created(location).body(type);
    }

    @PutMapping("/{id}")
    public ResponseEntity update(@PathVariable Long id, @RequestBody TruckType truckType) {
        return ResponseEntity.of(truckTypeService.update(id, truckType));
    }

    @DeleteMapping("{id}")
    public ResponseEntity delete(@PathVariable Long id) throws ConflictToDeleteException {
        truckTypeService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}")
    public ResponseEntity getById(@PathVariable Long id) {
        return ResponseEntity.of(truckTypeService.getById(id));
    }

    @GetMapping("")
    public ResponseEntity<Page<TruckType>> getAll(GetAllRequestParams requestParams) {
        return ResponseEntity.ok(truckTypeService.getAll(requestParams));
    }

    @GetMapping("/all")
    public ResponseEntity getAll() {
        return ResponseEntity.ok(truckTypeService.getAll());
    }
}
