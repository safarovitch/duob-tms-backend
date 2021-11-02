package tj.abad.duobtms.controller;

import lombok.RequiredArgsConstructor;
import lombok.Value;
import org.springframework.core.io.Resource;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import tj.abad.duobtms.database.projection.ClientOptionProjection;
import tj.abad.duobtms.database.projection.ClientReconciliationProjection;
import tj.abad.duobtms.dto.ClientDto;
import tj.abad.duobtms.exception.DuplicateException;
import tj.abad.duobtms.request.ChangePasswordRequest;
import tj.abad.duobtms.request.GetAllRequestParams;
import tj.abad.duobtms.response.ClientCargosProjection;
import tj.abad.duobtms.response.ClientReconciliationProjectionImpl;
import tj.abad.duobtms.response.ImageResponse;
import tj.abad.duobtms.security.UserDetailsAdapter;
import tj.abad.duobtms.service.ClientService;
import tj.abad.duobtms.service.UserService;
import tj.abad.duobtms.utils.SessionUtils;

import javax.validation.Valid;
import java.math.BigDecimal;
import java.text.ParseException;
import java.util.List;
import java.util.Objects;

@RequiredArgsConstructor
@RestController
@RequestMapping("clients")
public class ClientController {
    private final ClientService clientService;
    private final UserService userService;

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

    @GetMapping("/all")
    public ResponseEntity<List<ClientOptionProjection>> getAll() {
        return ResponseEntity.ok(clientService.getAll());
    }

    @GetMapping("profile")
    public ResponseEntity<ClientDto> getById(@AuthenticationPrincipal UserDetailsAdapter userDetails) {
        return ResponseEntity.ok(clientService.getById(userDetails.getUser().getId()));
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

    @GetMapping("{id}")
    public ResponseEntity<ClientDto> getById(@PathVariable Long id) {
        return ResponseEntity.ok(clientService.getById(id));
    }

    @GetMapping("balance")
    public ResponseEntity<BigDecimal> balance(@AuthenticationPrincipal UserDetailsAdapter userDetails){
        return ResponseEntity.ok(clientService.getBalance(userDetails.getUser().getId()));
    }

    @GetMapping("income-cargos")
    public ResponseEntity<Page<ClientCargosProjection>> getAllIncomeCargos(GetAllRequestParams requestParams) {
        return ResponseEntity.ok(clientService.getAllIncomeCargos(requestParams));
    }

    @GetMapping("income-cargos/{id}")
    public ResponseEntity<Page<ClientCargosProjection>> getAllIncomeCargosById(@PathVariable Long id, GetAllRequestParams requestParams) {
        return ResponseEntity.ok(clientService.getAllIncomeCargosByClientId(id, requestParams));
    }

    @GetMapping("reconciliation")
    public ResponseEntity<Page<ClientReconciliationProjectionImpl>> getClientReconciliation(@Valid GetAllRequestParams requestParams) throws ParseException {
        return ResponseEntity.ok(clientService.getClientReconciliation(Objects.requireNonNull(SessionUtils.currentClient()).getId(), requestParams));
    }

    @GetMapping("reconciliation/{id}")
    public ResponseEntity<Page<ClientReconciliationProjectionImpl>> getClientReconciliation(@PathVariable Long id, @Valid GetAllRequestParams requestParams) throws ParseException {
        return ResponseEntity.ok(clientService.getClientReconciliation(id, requestParams));
    }
}
