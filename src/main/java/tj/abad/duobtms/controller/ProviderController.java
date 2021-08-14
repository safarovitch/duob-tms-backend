package tj.abad.duobtms.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import tj.abad.duobtms.database.model.Provider;
import tj.abad.duobtms.dto.ProviderDto;
import tj.abad.duobtms.dto.WarehouseDto;
import tj.abad.duobtms.security.UserDetailsAdapter;
import tj.abad.duobtms.service.ProviderService;


import javax.validation.Valid;
import java.net.URI;
import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/providers")
public class ProviderController {
    private final ProviderService providerService;

    @GetMapping("")
    public ResponseEntity<List<Provider>> getAll() {
        return ResponseEntity.ok(providerService.getAll());
    }

    @DeleteMapping("{providerId}")
    public ResponseEntity delete(@PathVariable Long providerId) {
        providerService.delete(providerId);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("")
    public ResponseEntity create(@Valid @RequestBody ProviderDto providerDto) {
        ProviderDto providerReturned = providerService.create(providerDto);

        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(providerReturned.getId())
                .toUri();
        return ResponseEntity.created(location).body(providerReturned);
    }

    @PutMapping("")
    public ResponseEntity update(@PathVariable Long id, @Valid @RequestBody ProviderDto providerDto) {
        return ResponseEntity.of(providerService.update(id, providerDto));
    }

    @GetMapping("/{providerId}")
    public ResponseEntity getById(@PathVariable Long providerId) {
        return ResponseEntity.of(providerService.getById(providerId));
    }





}
