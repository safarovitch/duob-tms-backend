package tj.abad.duobtms.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tj.abad.duobtms.dto.TariffDto;
import tj.abad.duobtms.exception.ConflictToDeleteException;
import tj.abad.duobtms.exception.DuplicateException;
import tj.abad.duobtms.request.GetAllRequestParams;
import tj.abad.duobtms.service.TariffService;

import javax.validation.Valid;

@RequiredArgsConstructor
@RestController
@RequestMapping("tariffs")
public class TariffController {
    private final TariffService tariffService;

    @PostMapping("")
    public ResponseEntity<TariffDto> create(@Valid @RequestBody TariffDto tariffDto) throws DuplicateException {
        return ResponseEntity.accepted().body(tariffService.save(tariffDto));
    }

    @PutMapping("")
    public ResponseEntity<TariffDto> update(@Valid @RequestBody TariffDto tariffDto) throws DuplicateException {
        return ResponseEntity.accepted().body(tariffService.update(tariffDto));
    }

    @DeleteMapping("{tariffId}")
    public ResponseEntity delete(@PathVariable Long tariffId) throws ConflictToDeleteException {
        tariffService.delete(tariffId);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("")
    public ResponseEntity<Page<TariffDto>> getAll(@Valid GetAllRequestParams requestParams) {
        return ResponseEntity.ok(tariffService.getAll(requestParams));
    }
}
