package tj.abad.duobtms.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import tj.abad.duobtms.database.model.TruckType;
import tj.abad.duobtms.service.TruckTypeService;

import java.net.URI;
import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("truckTypes")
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
        var type = truckTypeService.update(id, truckType);
        return ResponseEntity.ok(type);
    }

    @DeleteMapping("{id}")
    public ResponseEntity delete(@PathVariable Long id) {
        truckTypeService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}")
    public ResponseEntity getById(@PathVariable Long id) {
        var type = truckTypeService.getById(id);
        return ResponseEntity.ok(type);
    }

    @GetMapping("")
    public ResponseEntity<List<TruckType>> getAll() {
        var types = truckTypeService.getAll();
        return ResponseEntity.ok(types);
    }
}
