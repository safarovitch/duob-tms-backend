package tj.abad.duobtms.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tj.abad.duobtms.database.projection.TariffOptionProjection;
import tj.abad.duobtms.dto.TariffDto;
import tj.abad.duobtms.request.GetAllRequestParams;
import tj.abad.duobtms.service.TariffService;

import javax.validation.Valid;
import java.time.LocalDate;
import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("tariffs")
public class TariffController {
    private final TariffService service;

    @PostMapping("")
    public ResponseEntity<TariffDto> create(@Valid @RequestBody TariffDto tariffDto) {
        return ResponseEntity.accepted().body(service.save(tariffDto));
    }

    @PutMapping("")
    public ResponseEntity<TariffDto> update(@Valid @RequestBody TariffDto tariffDto) {
        return ResponseEntity.accepted().body(service.update(tariffDto));
    }

    @PutMapping("/{tariffId}")
    public ResponseEntity setDefault(@PathVariable Long tariffId) {
        service.setDefault(tariffId);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("{tariffId}")
    public ResponseEntity delete(@PathVariable Long tariffId) {
        service.delete(tariffId);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("")
    public ResponseEntity<Page<TariffDto>> getAll(@Valid GetAllRequestParams requestParams) {
        return ResponseEntity.ok(service.getAll(requestParams));
    }

    @GetMapping("{tariffId}/history")
    public ResponseEntity<List<TariffDto>> getTariffHistoryById(@PathVariable Long tariffId) {
        return ResponseEntity.ok(service.getTariffHistoryById(tariffId));
    }

    @GetMapping("/option")
    public ResponseEntity<List<TariffOptionProjection>> getAll(@RequestParam Long tariffId) {
        return ResponseEntity.ok(service.getAllForOption(tariffId));
    }

    @GetMapping("{id}/prev-date")
    public ResponseEntity<LocalDate> getPrevDate(@PathVariable Long id) {
        return ResponseEntity.ok(service.getPrevDate(id));
    }
}
