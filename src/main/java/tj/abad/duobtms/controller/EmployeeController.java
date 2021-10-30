package tj.abad.duobtms.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.core.io.Resource;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import tj.abad.duobtms.database.projection.EmployeeOptionProjection;
import tj.abad.duobtms.dto.EmployeeDto;
import tj.abad.duobtms.exception.DuplicateException;
import tj.abad.duobtms.request.ChangePasswordRequest;
import tj.abad.duobtms.request.GetAllRequestParams;
import tj.abad.duobtms.response.ImageResponse;
import tj.abad.duobtms.security.UserDetailsAdapter;
import tj.abad.duobtms.service.EmployeeService;
import tj.abad.duobtms.service.UserService;

import javax.validation.Valid;
import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("employees")
public class EmployeeController {
    private final EmployeeService employeeService;
    private final UserService userService;

    @PostMapping("")
    public ResponseEntity<EmployeeDto> create(@Valid @RequestBody EmployeeDto employeeDto) throws DuplicateException {
        return ResponseEntity.accepted().body(employeeService.save(employeeDto));
    }

    @PutMapping("")
    public ResponseEntity<EmployeeDto> update(@Valid @RequestBody EmployeeDto employeeDto) throws DuplicateException {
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

    @GetMapping("/all")
    public ResponseEntity<List<EmployeeOptionProjection>> getAll() {
        return ResponseEntity.ok(employeeService.getAll());
    }

//    @PutMappingping("avatar")
//    public ResponseEntity uploadImage(@RequestParam("file") MultipartFile file, @AuthenticationPrincipal UserDetailsAdapter userDetails) {
//        employeeService.uploadProfileImage(file, userDetails.getUser().getId());
//        return ResponseEntity.ok().build();
//    }

    @GetMapping("profile")
    public ResponseEntity<EmployeeDto> getById(@AuthenticationPrincipal UserDetailsAdapter userDetails) {
        return ResponseEntity.ok(employeeService.getById(userDetails.getUser().getId()));
    }

    @GetMapping("{id}")
    public ResponseEntity<EmployeeDto> getById(@PathVariable Long id) {
        return ResponseEntity.ok(employeeService.getById(id));
    }


    @PutMapping("avatar")
    public ResponseEntity<ImageResponse> uploadImage(@RequestParam("file") MultipartFile file, @AuthenticationPrincipal UserDetailsAdapter userDetails) {
        return ResponseEntity.ok(userService.uploadProfileImage(file, userDetails.getUser().getId()));
    }

    @DeleteMapping("avatar/{fileName}")
    public ResponseEntity deleteProfileImage(@PathVariable("fileName") String fileName, @AuthenticationPrincipal UserDetailsAdapter userDetails) {
        userService.deleteProfileImage(fileName, userDetails.getUser().getId());
        return ResponseEntity.ok().build();
    }

    @GetMapping("image/{name}")
    public ResponseEntity<Resource> loadProfileImage(@PathVariable("name") String name) {
        var file = userService.loadProfileImage(name);
        return ResponseEntity
                .ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"$name\"")
                .body(file);
    }

    @PutMapping("change-password")
    public ResponseEntity changePassword(@RequestBody ChangePasswordRequest changePasswordRequest,
                                         @AuthenticationPrincipal UserDetailsAdapter userDetails) {
        userService.changePassword(changePasswordRequest, userDetails.getUser().getId());
        return ResponseEntity.ok().build();
    }
}
