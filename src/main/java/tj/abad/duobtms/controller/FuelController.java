package tj.abad.duobtms.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tj.abad.duobtms.database.model.RefuelingType;
import tj.abad.duobtms.dto.FuelDto;
import tj.abad.duobtms.service.FuelService;

import javax.validation.Valid;
import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("road-fuels")
public class FuelController {
    private final FuelService service;

    @PostMapping("")
    public ResponseEntity<FuelDto> create(@Valid @RequestBody FuelDto dto) {
        return ResponseEntity.accepted().body(service.save(dto));
    }

    @PutMapping("")
    public ResponseEntity<FuelDto> update(@Valid @RequestBody FuelDto dto) {
        return ResponseEntity.accepted().body(service.update(dto));
    }

    @DeleteMapping("{fuelId}")
    public ResponseEntity delete(@PathVariable Long fuelId) {
        service.delete(fuelId);
        return ResponseEntity.ok().build();
    }

//    @GetMapping("")
//    public ResponseEntity<Page<CargoTypeDto>> getAll(@Valid GetAllRequestParams requestParams) {
//        return ResponseEntity.accepted().body(cargoTypeService.getAll(requestParams));
//    }

    @GetMapping("")
    public ResponseEntity<List<FuelDto>> getAll(@RequestParam Long roadId, @RequestParam RefuelingType type) {
        return ResponseEntity.accepted().body(service.getAll(roadId, type));
    }
}
