package tj.abad.duobtms.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tj.abad.duobtms.dto.CargoTypeDto;
import tj.abad.duobtms.dto.ProductDto;
import tj.abad.duobtms.exception.ConflictToDeleteException;
import tj.abad.duobtms.exception.DuplicateException;
import tj.abad.duobtms.request.GetAllRequestParams;
import tj.abad.duobtms.service.CargoTypeService;

import javax.validation.Valid;
import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("cargos-types")
public class CargoTypeController {
    private final CargoTypeService cargoTypeService;

    @PostMapping("")
    public ResponseEntity<CargoTypeDto> create(@Valid @RequestBody CargoTypeDto cargoTypeDto) throws DuplicateException {
        return ResponseEntity.accepted().body(cargoTypeService.save(cargoTypeDto));
    }

    @PutMapping("")
    public ResponseEntity<CargoTypeDto> update(@Valid @RequestBody CargoTypeDto cargoTypeDto) throws DuplicateException {
        return ResponseEntity.accepted().body(cargoTypeService.update(cargoTypeDto));
    }

    @DeleteMapping("{cargoTypeId}")
    public ResponseEntity delete(@PathVariable Long cargoTypeId) throws ConflictToDeleteException {
        cargoTypeService.delete(cargoTypeId);
        return ResponseEntity.ok().build();
    }

    @GetMapping("")
    public ResponseEntity<Page<CargoTypeDto>> getAll(@Valid GetAllRequestParams requestParams) {
        return ResponseEntity.accepted().body(cargoTypeService.getAll(requestParams));
    }

    @GetMapping("all")
    public ResponseEntity<List<CargoTypeDto>> getAll() {
        return ResponseEntity.accepted().body(cargoTypeService.getAll());
    }
}
