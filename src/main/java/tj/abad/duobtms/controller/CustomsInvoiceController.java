package tj.abad.duobtms.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tj.abad.duobtms.service.excel.CustomsInvoiceService;

import java.io.IOException;

@RestController
@RequestMapping("customs-invoice")
@RequiredArgsConstructor
public class CustomsInvoiceController {

    private final CustomsInvoiceService service;

    @GetMapping("/excel")
    public ResponseEntity<String> generateInvoice() throws IOException {
        service.generateInvoice();
        return ResponseEntity.ok("Generated");
    }
}
