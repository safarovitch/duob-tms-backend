package tj.abad.duobtms.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import tj.abad.duobtms.dto.WarehouseDto;
import tj.abad.duobtms.security.UserDetailsAdapter;
import tj.abad.duobtms.service.WarehouseService;

import javax.validation.Valid;
import java.net.URI;
import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/warehouses")
public class WarehouseController {
    private final WarehouseService warehouseService;

    @GetMapping("")
    public ResponseEntity<List<WarehouseDto>> getAll(@AuthenticationPrincipal UserDetailsAdapter currentUser) {

        if (currentUser != null) {
            return (currentUser.getAuthorities().contains(new SimpleGrantedAuthority("ADMIN"))) ?
                    ResponseEntity.ok(warehouseService.getAll(true)) :
                    ResponseEntity.ok(warehouseService.getAll(false));
        }
        return ResponseEntity.ok(warehouseService.getAll(false));
    }

    @GetMapping("/{id}")
    public ResponseEntity<WarehouseDto> getById(@AuthenticationPrincipal UserDetailsAdapter currentUser, @PathVariable Long id) {
        if (currentUser != null) {
            return (currentUser.getAuthorities().contains(new SimpleGrantedAuthority("ADMIN"))) ?
                    ResponseEntity.of(warehouseService.getById(id, true)) :
                    ResponseEntity.of(warehouseService.getById(id, false));
        }
        return ResponseEntity.of(warehouseService.getById(id,false));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity delete(@PathVariable Long id) {
        warehouseService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity update(@PathVariable Long id, @Valid @RequestBody WarehouseDto warehouseDto) {
        var updated = warehouseService.update(id, warehouseDto);
        return updated
                .map(value -> ResponseEntity.ok().body(value))
                .orElseGet(() -> {
                    var created = warehouseService.create(warehouseDto);
                    URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                            .path("/{id}")
                            .buildAndExpand(created.getId())
                            .toUri();
                    return ResponseEntity.created(location).body(created);
                });
    }

    @PostMapping("")
    public ResponseEntity<WarehouseDto> create(@Valid @RequestBody WarehouseDto warehouseDto) {
        var warehouse = warehouseService.create(warehouseDto);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(warehouse.getId())
                .toUri();
        return ResponseEntity.created(location).body(warehouse);
    }

}
