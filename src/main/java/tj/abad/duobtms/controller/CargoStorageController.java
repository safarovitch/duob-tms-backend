package tj.abad.duobtms.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tj.abad.duobtms.dto.CargoStorageDto;
import tj.abad.duobtms.request.GetAllRequestParams;
import tj.abad.duobtms.service.CargoStorageService;

@RequiredArgsConstructor
@RestController
@RequestMapping("cargo-storages")
public class CargoStorageController {

    private final CargoStorageService cargoStorageService;

    @PostMapping("")
    public ResponseEntity<CargoStorageDto> create(@RequestBody CargoStorageDto cargoStorageDto) {
        return ResponseEntity.accepted().body(cargoStorageService.create(cargoStorageDto));
    }

    @GetMapping("")
    public ResponseEntity<Page<CargoStorageDto>> getAll(GetAllRequestParams requestParams) {
        return ResponseEntity.ok(cargoStorageService.getAll(requestParams));
    }
}
