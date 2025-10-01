package tj.abad.duobtms.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tj.abad.duobtms.database.projection.CargoTypeOptionProjection;
import tj.abad.duobtms.dto.CargoTypeDto;
import tj.abad.duobtms.exception.ConflictToDeleteException;
import tj.abad.duobtms.request.GetAllRequestParams;
import tj.abad.duobtms.service.CargoTypeService;
import tj.abad.duobtms.sync.projection.CargoTypeProjection;

import javax.validation.Valid;
import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("cargos-types")
public class CargoTypeController {
    private final CargoTypeService service;

    @PostMapping("")
    public ResponseEntity<CargoTypeDto> create(@Valid @RequestBody CargoTypeDto cargoTypeDto) {
        return ResponseEntity.accepted().body(service.save(cargoTypeDto));
    }

    @PutMapping("")
    public ResponseEntity<CargoTypeDto> update(@Valid @RequestBody CargoTypeDto cargoTypeDto) {
        return ResponseEntity.accepted().body(service.update(cargoTypeDto));
    }

    @PutMapping("/{cargoTypeId}")
    public ResponseEntity setDefault(@PathVariable Long cargoTypeId) {
        service.setDefault(cargoTypeId);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("{cargoTypeId}")
    public ResponseEntity delete(@PathVariable Long cargoTypeId) throws ConflictToDeleteException {
        service.delete(cargoTypeId);
        return ResponseEntity.ok().build();
    }

    @GetMapping("")
    public ResponseEntity<Page<CargoTypeDto>> getAll(@Valid GetAllRequestParams requestParams) {
        return ResponseEntity.accepted().body(service.getAll(requestParams));
    }

    @GetMapping("all")
    public ResponseEntity<List<CargoTypeDto>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }


    @GetMapping("/option")
    public ResponseEntity<List<CargoTypeOptionProjection>> getAllForOption() {
        return ResponseEntity.ok(service.getAllForOption());
    }

}
