package tj.abad.duobtms.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tj.abad.duobtms.dto.ClientDto;
import tj.abad.duobtms.dto.EmployeeDto;
import tj.abad.duobtms.exception.DuplicateException;
import tj.abad.duobtms.request.GetAllRequestParams;
import tj.abad.duobtms.service.ClientService;
import tj.abad.duobtms.service.EmployeeService;

import javax.validation.Valid;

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
}
