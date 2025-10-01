package tj.abad.duobtms.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tj.abad.duobtms.database.projection.CustomCodeOptionProjection;
import tj.abad.duobtms.database.projection.TariffOptionProjection;
import tj.abad.duobtms.dto.CustomCodeDto;
import tj.abad.duobtms.exception.ConflictToDeleteException;
import tj.abad.duobtms.request.GetAllRequestParams;
import tj.abad.duobtms.service.CustomCodeService;

import javax.validation.Valid;
import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("customs-codes")
public class CustomCodeController {
    private final CustomCodeService service;

    @PostMapping("")
    public ResponseEntity<CustomCodeDto> create(@Valid @RequestBody CustomCodeDto customCodeDto){
        return ResponseEntity.accepted().body(service.save(customCodeDto));
    }

    @PutMapping("")
    public ResponseEntity<CustomCodeDto> update(@Valid @RequestBody CustomCodeDto customCodeDto){
        return ResponseEntity.accepted().body(service.update(customCodeDto));
    }

    @PutMapping("/{customCodeId}")
    public ResponseEntity setDefault(@PathVariable Long customCodeId) {
        service.setDefault(customCodeId);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("{customCodeId}")
    public ResponseEntity delete(@PathVariable Long customCodeId) throws ConflictToDeleteException {
        service.delete(customCodeId);
        return ResponseEntity.ok().build();
    }

    @GetMapping("")
    public ResponseEntity<Page<CustomCodeDto>> getAll(@Valid GetAllRequestParams requestParams) {
        return ResponseEntity.accepted().body(service.getAll(requestParams));
    }

    @GetMapping("/option")
    public ResponseEntity<List<CustomCodeOptionProjection>> getAll() {
        return ResponseEntity.ok(service.getAllForOption());
    }
}
