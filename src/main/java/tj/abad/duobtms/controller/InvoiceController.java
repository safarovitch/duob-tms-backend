package tj.abad.duobtms.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tj.abad.duobtms.request.CreateInvoiceRequest;
import tj.abad.duobtms.request.GetAllRequestParams;
import tj.abad.duobtms.request.UpdateInvoiceRequest;
import tj.abad.duobtms.response.InvoiceProjection;
import tj.abad.duobtms.response.RoadForInvoiceProjection;
import tj.abad.duobtms.service.InvoiceService;

import javax.validation.Valid;
import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("invoices")
public class InvoiceController {
    private final InvoiceService invoiceService;

    @PostMapping("")
    public ResponseEntity<InvoiceProjection> create(@RequestBody CreateInvoiceRequest invoiceRequest) {
        return ResponseEntity.ok(invoiceService.create(invoiceRequest));
    }

    @PostMapping("{invoiceId}/copy")
    public ResponseEntity<InvoiceProjection> create(@PathVariable Long invoiceId) {
        return ResponseEntity.ok(invoiceService.copy(invoiceId));
    }

    @PutMapping("")
    public ResponseEntity<InvoiceProjection> update(@RequestBody UpdateInvoiceRequest invoiceRequest) {
        return ResponseEntity.ok(invoiceService.update(invoiceRequest));
    }

    @GetMapping("")
    public ResponseEntity<Page<InvoiceProjection>> getAll(@Valid GetAllRequestParams requestParams) {
        return ResponseEntity.ok(invoiceService.getAll(requestParams));
    }

    @GetMapping("{id}")
    public ResponseEntity<InvoiceProjection> getById(@PathVariable Long id) {
        return ResponseEntity.ok(invoiceService.getById(id));
    }

    @GetMapping("roads")
    public ResponseEntity<List<RoadForInvoiceProjection>> getAllRoads() {
        return ResponseEntity.ok(invoiceService.getAllRoadsWithoutInvoice());
    }
}
