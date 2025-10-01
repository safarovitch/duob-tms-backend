package tj.abad.duobtms.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.core.io.Resource;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import tj.abad.duobtms.request.EmployeeAccountGetRequest;
import tj.abad.duobtms.request.EmployeeAccountRequest;
import tj.abad.duobtms.response.EmployeeAccountDetailProjection;
import tj.abad.duobtms.response.EmployeeAccountProjection;
import tj.abad.duobtms.response.ImageResponse;
import tj.abad.duobtms.service.EmployeeAccountService;

import javax.validation.Valid;
import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("employee-accounts")
public class EmployeeAccountController {
    private final EmployeeAccountService service;

    @PostMapping("")
    public ResponseEntity<EmployeeAccountDetailProjection> create(@Valid @RequestBody EmployeeAccountRequest request) {
        return ResponseEntity.accepted().body(service.save(request));
    }

    @PutMapping("")
    public ResponseEntity<EmployeeAccountDetailProjection> update(@Valid @RequestBody EmployeeAccountRequest request) {
        return ResponseEntity.accepted().body(service.update(request));
    }

    @DeleteMapping("{employeeAccountId}")
    public ResponseEntity delete(@PathVariable Long employeeAccountId) {
        service.delete(employeeAccountId);
        return ResponseEntity.ok().build();
    }

    @GetMapping("{employeeId}")
    public ResponseEntity<Page<EmployeeAccountDetailProjection>> getAllByEmployeeId(@PathVariable Long employeeId, @Valid EmployeeAccountGetRequest request) {
        return ResponseEntity.accepted().body(service.getAllByEmployeeId(employeeId, request));
    }

    @GetMapping("")
    public ResponseEntity<List<EmployeeAccountProjection>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @PutMapping("cashier-confirmation/{id}")
    public ResponseEntity cashierConfirmation(@PathVariable Long id) {
        service.cashierConfirmation(id);
        return ResponseEntity.ok().build();
    }

    @PutMapping("admin-confirmation/{id}")
    public ResponseEntity adminConfirmation(@PathVariable Long id) {
        service.adminConfirmation(id);
        return ResponseEntity.ok().build();
    }

    @PutMapping("{employeeAccountId}/file")
    public ResponseEntity<ImageResponse> uploadFile(@RequestParam("file") MultipartFile file, @PathVariable Long employeeAccountId) {
        return ResponseEntity.ok(service.uploadFile(file, employeeAccountId));
    }

    @DeleteMapping("{employeeAccountId}/file")
    public ResponseEntity deleteFile(@PathVariable Long employeeAccountId) {
        service.deleteFile(employeeAccountId);
        return ResponseEntity.ok().build();
    }

    @GetMapping("file/{name}")
    public ResponseEntity<Resource> loadFile(@PathVariable String name) {
        var file = service.loadFile(name);
        return ResponseEntity
                .ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"$name\"")
                .body(file);
    }
}