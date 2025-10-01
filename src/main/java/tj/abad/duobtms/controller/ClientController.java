package tj.abad.duobtms.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.core.io.InputStreamResource;
import org.springframework.core.io.Resource;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import tj.abad.duobtms.database.projection.ClientOptionProjection;
import tj.abad.duobtms.dto.ClientDto;
import tj.abad.duobtms.request.ChangePasswordRequest;
import tj.abad.duobtms.request.GetAllRequestParams;
import tj.abad.duobtms.response.ClientCargosProjection;
import tj.abad.duobtms.response.ClientReconciliationProjectionImpl;
import tj.abad.duobtms.response.ImageResponse;
import tj.abad.duobtms.response.TotalCargoResponse;
import tj.abad.duobtms.security.UserDetailsAdapter;
import tj.abad.duobtms.service.ClientService;
import tj.abad.duobtms.service.UserService;
import tj.abad.duobtms.service.excel.CargoVolumeReport;
import tj.abad.duobtms.utils.SessionUtils;

import javax.validation.Valid;
import java.io.FileInputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

@RequiredArgsConstructor
@RestController
@RequestMapping("clients")
public class ClientController {
    private final ClientService service;
    private final UserService userService;
    private final CargoVolumeReport volumeReport;

    @PostMapping("")
    public ResponseEntity<ClientDto> create(@RequestBody ClientDto clientDto) {
        return ResponseEntity.accepted().body(service.save(clientDto));
    }

    @PutMapping("")
    public ResponseEntity<ClientDto> update(@RequestBody ClientDto clientDto) {
        return ResponseEntity.accepted().body(service.update(clientDto));
    }

    @DeleteMapping("{clientId}")
    public ResponseEntity delete(@PathVariable Long clientId) {
        service.delete(clientId);
        return ResponseEntity.ok().build();
    }

    @GetMapping("")
    public ResponseEntity<Page<ClientDto>> getAll(@Valid GetAllRequestParams requestParams) {
        return ResponseEntity.ok(service.getAll(requestParams));
    }

    @GetMapping("/all")
    public ResponseEntity<List<ClientOptionProjection>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/option")
    public ResponseEntity<List<ClientOptionProjection>> getAllForOption() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("profile")
    public ResponseEntity<ClientDto> getById(@AuthenticationPrincipal UserDetailsAdapter userDetails) {
        return ResponseEntity.ok(service.getById(userDetails.getUser().getId()));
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
        return ResponseEntity.ok(service.getById(id));
    }

    @GetMapping("balance")
    public ResponseEntity<BigDecimal> balance(@AuthenticationPrincipal UserDetailsAdapter userDetails) {
        return ResponseEntity.ok(service.getBalance(userDetails.getUser().getId()));
    }

    @GetMapping("income-cargos")
    public ResponseEntity<Page<ClientCargosProjection>> getAllIncomeCargos(GetAllRequestParams requestParams) {
        return ResponseEntity.ok(service.getAllIncomeCargos(requestParams));
    }

    @GetMapping("income-cargos/{id}")
    public ResponseEntity<Page<ClientCargosProjection>> getAllIncomeCargosById(@PathVariable Long id, GetAllRequestParams requestParams) {
        return ResponseEntity.ok(service.getAllIncomeCargosByClientId(id, requestParams));
    }

    @GetMapping("{id}/total-cargos")
    public ResponseEntity<TotalCargoResponse> getTotalOfCargoById(@PathVariable Long id, GetAllRequestParams requestParams) {
        return ResponseEntity.ok(service.getTotalOfCargo(id, requestParams));
    }

    @GetMapping("/total-cargos")
    public ResponseEntity<TotalCargoResponse> getTotalOfCargoById(GetAllRequestParams requestParams) {
        var client = SessionUtils.currentClient();
        return ResponseEntity.ok(service.getTotalOfCargo(client.getId(), requestParams));
    }

    @GetMapping(value = "{id}/volume-report/generate")
    public ResponseEntity<Object> generateInvoice(@PathVariable Long id, GetAllRequestParams requestParams) throws IOException {
        var fileName = volumeReport.createExcelFile(id, requestParams);
        return ResponseEntity.ok(Collections.singletonMap("fileName", fileName));
    }

    @GetMapping("{fileName}/volume-report/download")
    public ResponseEntity<Resource> downloadInvoice(@PathVariable String fileName) throws IOException {
        var file = volumeReport.downloadReport(fileName);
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

    @GetMapping("reconciliation")
    public ResponseEntity<Page<ClientReconciliationProjectionImpl>> getClientReconciliation(@Valid GetAllRequestParams requestParams) {
        return ResponseEntity.ok(service.getClientReconciliation(Objects.requireNonNull(SessionUtils.currentClient()).getId(), requestParams));
    }

    @GetMapping("reconciliation/{id}")
    public ResponseEntity<Page<ClientReconciliationProjectionImpl>> getClientReconciliation(@PathVariable Long id, @Valid GetAllRequestParams requestParams) {
        return ResponseEntity.ok(service.getClientReconciliation(id, requestParams));
    }
}
