package tj.abad.duobtms.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tj.abad.duobtms.dto.CustomCodeDto;
import tj.abad.duobtms.exception.ConflictToDeleteException;
import tj.abad.duobtms.exception.DuplicateException;
import tj.abad.duobtms.request.GetAllRequestParams;
import tj.abad.duobtms.service.CustomCodeService;

import javax.validation.Valid;

@RequiredArgsConstructor
@RestController
@RequestMapping("customs-codes")
public class CustomCodeController {
    private final CustomCodeService customCodeService;

    @PostMapping("")
    public ResponseEntity<CustomCodeDto> create(@Valid @RequestBody CustomCodeDto customCodeDto) throws DuplicateException {
        return ResponseEntity.accepted().body(customCodeService.save(customCodeDto));
    }

    @PutMapping("")
    public ResponseEntity<CustomCodeDto> update(@Valid @RequestBody CustomCodeDto customCodeDto) throws DuplicateException {
        return ResponseEntity.accepted().body(customCodeService.update(customCodeDto));
    }

    @DeleteMapping("{customCodeId}")
    public ResponseEntity delete(@PathVariable Long customCodeId) throws ConflictToDeleteException {
        customCodeService.delete(customCodeId);
        return ResponseEntity.ok().build();
    }

    @GetMapping("")
    public ResponseEntity<Page<CustomCodeDto>> getAll(@Valid GetAllRequestParams requestParams) {
        return ResponseEntity.accepted().body(customCodeService.getAll(requestParams));
    }
}
