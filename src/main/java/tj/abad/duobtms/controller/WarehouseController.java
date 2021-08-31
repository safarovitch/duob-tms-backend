package tj.abad.duobtms.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import tj.abad.duobtms.dto.CargoTypeDto;
import tj.abad.duobtms.dto.WarehouseDto;
import tj.abad.duobtms.exception.ConflictToDeleteException;
import tj.abad.duobtms.exception.DuplicateException;
import tj.abad.duobtms.request.GetAllRequestParams;
import tj.abad.duobtms.service.WarehouseService;

import javax.validation.Valid;
import java.net.URI;
import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/warehouses")
public class WarehouseController {
    private final WarehouseService warehouseService;

    @PostMapping("")
    public ResponseEntity<WarehouseDto> create(@Valid @RequestBody WarehouseDto warehouseDto) throws DuplicateException {
        var warehouse = warehouseService.create(warehouseDto);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(warehouse.getId())
                .toUri();
        return ResponseEntity.created(location).body(warehouse);
    }

    @PutMapping("/{id}")
    public ResponseEntity<WarehouseDto> update(@PathVariable Long id, @Valid @RequestBody WarehouseDto warehouseDto) throws DuplicateException {
        return ResponseEntity.of(warehouseService.update(id, warehouseDto));
    }

    @GetMapping("")
    public ResponseEntity<Page<WarehouseDto>> getAll(GetAllRequestParams requestParams) {
        return ResponseEntity.ok(warehouseService.getAll(requestParams));
    }

    @GetMapping("all")
    public ResponseEntity<List<WarehouseDto>> getAll() {
        return ResponseEntity.accepted().body(warehouseService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<WarehouseDto> getById(@PathVariable Long id) {
        return ResponseEntity.of(warehouseService.getById(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity delete(@PathVariable Long id) throws ConflictToDeleteException {
        warehouseService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
