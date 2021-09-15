package tj.abad.duobtms.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import tj.abad.duobtms.dto.DriverDto;
import tj.abad.duobtms.exception.DuplicateException;
import tj.abad.duobtms.request.GetAllRequestParams;
import tj.abad.duobtms.service.DriverService;

import javax.validation.Valid;
import java.net.URI;

@RequiredArgsConstructor
@RestController
@RequestMapping("/drivers")
public class DriverController {

    private final DriverService driverService;

    @PostMapping("")
    public ResponseEntity create(@Valid @RequestBody DriverDto driverDto) throws DuplicateException {
        var driver = driverService.create(driverDto);

        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(driver.getId())
                .toUri();
        return ResponseEntity.created(location).body(driver);
    }

    @PutMapping("/{id}")
    public ResponseEntity update(@PathVariable Long id, @Valid @RequestBody DriverDto driverDto) throws DuplicateException {
        return ResponseEntity.of(driverService.update(id, driverDto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity delete(@PathVariable Long id) {
        driverService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}")
    public ResponseEntity getById(@PathVariable Long id) {
        var driver = driverService.getById(id);
        return ResponseEntity.of(driver);
    }

    @GetMapping("")
    public ResponseEntity<Page<DriverDto>> getAll(GetAllRequestParams requestParams) {
        var drivers = driverService.getAll(requestParams);
        return ResponseEntity.ok(drivers);
    }

}
