package tj.abad.duobtms.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tj.abad.duobtms.dto.EmployeeDto;
import tj.abad.duobtms.request.GetAllRequestParams;
import tj.abad.duobtms.service.EmployeeService;

import javax.validation.Valid;

@RequiredArgsConstructor
@RestController
@RequestMapping("employees")
public class EmployeeController {
    private final EmployeeService employeeService;

    @PostMapping("")
    public ResponseEntity<EmployeeDto> create(@Valid @RequestBody EmployeeDto employeeDto) {
        return ResponseEntity.accepted().body(employeeService.save(employeeDto));
    }

    @PutMapping("")
    public ResponseEntity<EmployeeDto> update(@Valid @RequestBody EmployeeDto employeeDto) {
        return ResponseEntity.accepted().body(employeeService.update(employeeDto));
    }

    @DeleteMapping("{employeeId}")
    public ResponseEntity delete(@PathVariable Long employeeId) {
        employeeService.delete(employeeId);
        return ResponseEntity.ok().build();
    }

    @GetMapping("")
    public ResponseEntity<Page<EmployeeDto>> getAll(@Valid GetAllRequestParams requestParams) {
        return ResponseEntity.accepted().body(employeeService.getAll(requestParams));
    }
}
