package tj.abad.duobtms.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.core.io.InputStreamResource;
import org.springframework.core.io.Resource;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tj.abad.duobtms.service.excel.ExcelFillerManager;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Collections;

@RequiredArgsConstructor
@RestController
@RequestMapping("customs-invoice")
public class CustomsInvoiceController {

    private final ExcelFillerManager excelFillerManager;

    @GetMapping(value = "/excel/{roadId}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Object> generateInvoice(@PathVariable Long roadId) throws IOException {
        var fileName = excelFillerManager.createExcelFile(roadId);
        return ResponseEntity.ok(Collections.singletonMap("fileName", fileName));
    }

    @GetMapping("/excel/download/{fileName}")
    public ResponseEntity<Resource> downloadInvoice(@PathVariable String fileName) throws IOException {
        var file = excelFillerManager.downloadReport(fileName);
        try {
            return ResponseEntity
                    .ok()
                    .contentLength(file.length())
                    .contentType(MediaType.parseMediaType("application/octet-stream"))
                    .body(new InputStreamResource(new FileInputStream(file)));
        } finally {
            file.delete();
        }
    }


}
