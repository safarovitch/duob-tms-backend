package tj.abad.duobtms.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import tj.abad.duobtms.database.projection.ProviderOptionProjection;
import tj.abad.duobtms.dto.ProviderDto;
import tj.abad.duobtms.request.GetAllRequestParams;
import tj.abad.duobtms.service.ProviderService;

import javax.validation.Valid;
import java.net.URI;
import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/providers")
public class ProviderController {
    private final ProviderService service;

    @GetMapping("")
    public ResponseEntity<Page<ProviderDto>> getAll(GetAllRequestParams requestParams) {
        return ResponseEntity.accepted().body(service.getAll(requestParams));
    }

    @DeleteMapping("{providerId}")
    public ResponseEntity delete(@PathVariable Long providerId) {
        service.delete(providerId);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("")
    public ResponseEntity create(@Valid @RequestBody ProviderDto providerDto) {
        ProviderDto providerReturned = service.create(providerDto);

        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(providerReturned.getId())
                .toUri();
        return ResponseEntity.created(location).body(providerReturned);
    }

    @PutMapping("/{providerId}")
    public ResponseEntity update(@PathVariable Long providerId, @Valid @RequestBody ProviderDto providerDto) {
        return ResponseEntity.of(service.update(providerId, providerDto));
    }

    @GetMapping("/{providerId}")
    public ResponseEntity<ProviderDto> getById(@PathVariable Long providerId) {
        return ResponseEntity.of(service.getById(providerId));
    }

    @GetMapping("/option")
    public ResponseEntity<List<ProviderOptionProjection>> getAllForOption() {
        return ResponseEntity.ok(service.getAllForOption());
    }

}
