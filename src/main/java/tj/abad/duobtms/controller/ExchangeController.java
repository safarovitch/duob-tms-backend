package tj.abad.duobtms.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tj.abad.duobtms.dto.ExchangeDto;
import tj.abad.duobtms.service.ExchangeService;

import javax.validation.Valid;
import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("exchanges")
public class ExchangeController {
    private final ExchangeService service;

    @PostMapping("")
    public ResponseEntity<ExchangeDto> create(@Valid @RequestBody ExchangeDto dto) {
        return ResponseEntity.accepted().body(service.save(dto));
    }

    @PutMapping("")
    public ResponseEntity<ExchangeDto> update(@Valid @RequestBody ExchangeDto dto) {
        return ResponseEntity.accepted().body(service.update(dto));
    }

    @DeleteMapping("{exchangeId}")
    public ResponseEntity delete(@PathVariable Long exchangeId) {
        service.delete(exchangeId);
        return ResponseEntity.ok().build();
    }

    @GetMapping("")
    public ResponseEntity<List<ExchangeDto>> getAll() {
        return ResponseEntity.accepted().body(service.getAll());
    }
}