package tj.abad.duobtms.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tj.abad.duobtms.database.model.ClientCredit;
import tj.abad.duobtms.database.projection.ClientCreditHistoryProjection;
import tj.abad.duobtms.database.projection.ClientCreditProjection;
import tj.abad.duobtms.request.ClientCreditRequest;
import tj.abad.duobtms.request.GetAllRequestParams;
import tj.abad.duobtms.service.ClientCreditService;

import javax.validation.Valid;
import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("client-credits")
public class ClientCreditController {
    private final ClientCreditService service;

    @PostMapping("")
    public ResponseEntity<ClientCreditProjection> create(@Valid @RequestBody ClientCreditRequest request) {
        return ResponseEntity.accepted().body(service.create(request));
    }

    @PutMapping("")
    public ResponseEntity<ClientCreditProjection> update(@Valid @RequestBody ClientCreditRequest request) {
        return ResponseEntity.accepted().body(service.create(request));
    }

    @DeleteMapping("{clientCreditId}")
    public ResponseEntity delete(@PathVariable Long clientCreditId) {
        service.delete(clientCreditId);
        return ResponseEntity.ok().build();
    }

    @GetMapping("{clientId}")
    public ResponseEntity<Page<ClientCreditProjection>> getAllByClientId(@PathVariable Long clientId, GetAllRequestParams requestParams) {
        return ResponseEntity.ok().body(service.getAll(clientId, requestParams));
    }

    @GetMapping("")
    public ResponseEntity<Page<ClientCreditProjection>> getAll(GetAllRequestParams requestParams) {
        return ResponseEntity.ok().body(service.getAll(requestParams));
    }

    @GetMapping("/{clientCreditId}/history")
    public ResponseEntity<List<ClientCreditHistoryProjection>> getHistoryById(@PathVariable Long clientCreditId) {
        return ResponseEntity.ok().body(service.getHistoryById(clientCreditId));
    }

    @PutMapping("/{clientCreditId}/admin-approval")
    public ResponseEntity adminApproval(@PathVariable Long clientCreditId) {
        service.adminApproval(clientCreditId);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/{clientCreditId}/cashier-approval")
    public ResponseEntity cashierApproval(@PathVariable Long clientCreditId) {
        service.cashierApproval(clientCreditId);
        return ResponseEntity.ok().build();
    }

    @PostMapping("debt-repayment")
    public ResponseEntity debtRepayment(@Valid @RequestBody ClientCreditRequest request) {
        service.debtRepayment(request);
        return ResponseEntity.ok().build();
    }


}
