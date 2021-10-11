package tj.abad.duobtms.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tj.abad.duobtms.database.projection.ClientOptionProjection;
import tj.abad.duobtms.dto.ClientDto;
import tj.abad.duobtms.exception.DuplicateException;
import tj.abad.duobtms.request.GetAllRequestParams;
import tj.abad.duobtms.service.ClientService;

import javax.validation.Valid;
import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("clients")
public class ClientController {
    private final ClientService clientService;

    @PostMapping("")
    public ResponseEntity<ClientDto> create(@RequestBody ClientDto clientDto) throws DuplicateException {
        return ResponseEntity.accepted().body(clientService.save(clientDto));
    }

    @PutMapping("")
    public ResponseEntity<ClientDto> update(@RequestBody ClientDto clientDto) throws DuplicateException {
        return ResponseEntity.accepted().body(clientService.update(clientDto));
    }

    @DeleteMapping("{clientId}")
    public ResponseEntity delete(@PathVariable Long clientId) {
        clientService.delete(clientId);
        return ResponseEntity.ok().build();
    }

    @GetMapping("")
    public ResponseEntity<Page<ClientDto>> getAll(@Valid GetAllRequestParams requestParams) {
        return ResponseEntity.accepted().body(clientService.getAll(requestParams));
    }

    @GetMapping("/all")
    public ResponseEntity<List<ClientOptionProjection>> getAll() {
        return ResponseEntity.ok(clientService.getAll());
    }
}
