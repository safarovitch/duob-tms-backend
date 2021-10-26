package tj.abad.duobtms.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tj.abad.duobtms.request.EmployeeAccountGetRequest;
import tj.abad.duobtms.request.EmployeeAccountRequest;
import tj.abad.duobtms.response.EmployeeAccountDetailProjection;
import tj.abad.duobtms.response.EmployeeAccountProjection;
import tj.abad.duobtms.service.EmployeeAccountService;

import javax.validation.Valid;
import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("employee-accounts")
public class EmployeeAccountController {
    private final EmployeeAccountService employeeAccountService;

    @PostMapping("")
    public ResponseEntity<EmployeeAccountDetailProjection> create(@Valid @RequestBody EmployeeAccountRequest request) {
        return ResponseEntity.accepted().body(employeeAccountService.save(request));
    }

    @PutMapping("")
    public ResponseEntity<EmployeeAccountDetailProjection> update(@Valid @RequestBody EmployeeAccountRequest request) {
        return ResponseEntity.accepted().body(employeeAccountService.update(request));
    }

    @DeleteMapping("{employeeAccountId}")
    public ResponseEntity delete(@PathVariable Long employeeAccountId) {
        employeeAccountService.delete(employeeAccountId);
        return ResponseEntity.ok().build();
    }

    @GetMapping("{employeeId}")
    public ResponseEntity<List<EmployeeAccountDetailProjection>> getAllByEmployeeId(@PathVariable Long employeeId, @RequestBody EmployeeAccountGetRequest request) {
        return ResponseEntity.accepted().body(employeeAccountService.getAllByEmployeeId(employeeId, request));
    }

    @GetMapping("")
    public ResponseEntity<List<EmployeeAccountProjection>> getAll() {
        return ResponseEntity.ok(employeeAccountService.getAll());
    }

    @PutMapping("cashier-confirmation/{id}")
    public ResponseEntity cashierConfirmation(@PathVariable Long id) {
        employeeAccountService.cashierConfirmation(id);
        return ResponseEntity.ok().build();
    }

    @PutMapping("admin-confirmation/{id}")
    public ResponseEntity adminConfirmation(@PathVariable Long id) {
        employeeAccountService.adminConfirmation(id);
        return ResponseEntity.ok().build();
    }
}