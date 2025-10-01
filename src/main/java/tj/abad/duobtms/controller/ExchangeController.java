package tj.abad.duobtms.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import tj.abad.duobtms.dto.ExchangeDto;
import tj.abad.duobtms.request.ExchangeTransactionRequest;
import tj.abad.duobtms.request.GetAllRequestParams;
import tj.abad.duobtms.response.ExchangeTransactionResponse;
import tj.abad.duobtms.service.ExchangeService;
import tj.abad.duobtms.utils.SessionUtils;

import javax.validation.Valid;
import java.net.URI;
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

    @PostMapping("/transactions")
    public ResponseEntity<ExchangeTransactionResponse> createTransaction(@RequestBody ExchangeTransactionRequest request) {
        var extrns = service.createTransaction(request);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(extrns.getId())
                .toUri();
        return ResponseEntity.created(location).body(extrns);
    }

    @GetMapping("/transactions")
    public ResponseEntity<Page<ExchangeTransactionResponse>> getAll(GetAllRequestParams requestParams) {
        var currentUser = SessionUtils.currentUser();
        var userId = currentUser.getId();
        if (SessionUtils.isAdmin(currentUser)) {
            userId = null;
        }
        return ResponseEntity.ok(service.getAllTransactions(requestParams, userId));
    }

}