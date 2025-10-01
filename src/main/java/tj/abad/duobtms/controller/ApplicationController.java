package tj.abad.duobtms.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.core.io.Resource;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import tj.abad.duobtms.database.projection.ApplicationRoadAndDriverProjection;
import tj.abad.duobtms.database.projection.TotalTransactionProjection;
import tj.abad.duobtms.request.GetAllRequestParams;
import tj.abad.duobtms.request.application.*;
import tj.abad.duobtms.response.ApplicationArticleInResponse;
import tj.abad.duobtms.response.ApplicationArticleOutResponse;
import tj.abad.duobtms.response.ApplicationClientBalanceResponse;
import tj.abad.duobtms.response.ApplicationMoneyTransferResponse;
import tj.abad.duobtms.response.application.ApplicationCargoIssueResponse;
import tj.abad.duobtms.service.ApplicationService;

import javax.validation.Valid;
import java.net.URI;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@RequiredArgsConstructor
@RestController
@RequestMapping("applications")
public class ApplicationController {

    private final ApplicationService service;

    @GetMapping("{type}/total")
    public ResponseEntity<TotalTransactionProjection> getTotalBalance(@PathVariable(value = "type") String type,
                                                                      @RequestParam(value = "warehouseId", required = false) Long warehouseId,
                                                                      @RequestParam(value = "from") String from, @RequestParam(value = "to") String to) {
        var formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        var fromDate = (from == null) ? LocalDateTime.now().minusYears(10) : LocalDateTime.parse(from + " 00:00", formatter);
        var toDate = (to == null) ? LocalDateTime.now() : LocalDateTime.parse(to + " 23:59", formatter);

        var result = service.getTotalBalance(type, warehouseId, fromDate, toDate);
        return ResponseEntity.ok(result);
    }

    @PostMapping("income-client-balance")
    public ResponseEntity createClientBalance(@Valid @RequestBody ApplicationClientBalanceRequest applicationRequest) {
        var savedId = service.createClientBalance(applicationRequest);

        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(savedId)
                .toUri();
        return ResponseEntity.created(location).build();
    }

    @PutMapping("income-client-balance/{id}")
    public ResponseEntity updateIncomeClientBalance(@PathVariable Long id,
                                                    @Valid @RequestBody ApplicationClientBalanceRequest applicationRequest) {
        service.updateClientBalance(id, applicationRequest);
        return ResponseEntity.noContent().build();
    }


    @DeleteMapping("income-client-balance/{id}")
    public ResponseEntity deleteIncomeClientBalance(@PathVariable Long id) {
        service.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("income-client-balance")
    public ResponseEntity<Page<ApplicationClientBalanceResponse>> getAllIncomeClientBalance(GetAllRequestParams requestParams) {
        return ResponseEntity.ok(service.getAllByClientBalance(requestParams));
    }

    @PostMapping("income-by-article")
    public ResponseEntity createByArticleIn(@Valid @RequestBody ApplicationArticleInRequest applicationRequest) {
        var savedId = service.createByArticleIn(applicationRequest);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(savedId)
                .toUri();
        return ResponseEntity.created(location).build();
    }

    @PutMapping("income-by-article/{id}")
    public ResponseEntity updateIncomeByArticle(@RequestBody ApplicationArticleInRequest incomeApplicationArticleRequest,
                                                @PathVariable Long id) {
        service.updateByArticleIn(id, incomeApplicationArticleRequest);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("income-by-article/{id}")
    public ResponseEntity deleteIncomeArticle(@PathVariable Long id) {
        service.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("income-by-article")
    public ResponseEntity<Page<ApplicationArticleInResponse>> getAllByArticleIn(GetAllRequestParams requestParams) {
        return ResponseEntity.ok(service.getAllByArticleIn(requestParams));
    }

    @PostMapping("outcome-by-article")
    public ResponseEntity createByArticleOut(@Valid @RequestBody ApplicationArticleOutRequest outcomeApplicationRequest) {
        var savedId = service.createByArticleOut(outcomeApplicationRequest);

        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(savedId)
                .toUri();
        return ResponseEntity.created(location).build();
    }

    @GetMapping("outcome-by-article")
    public ResponseEntity<Page<ApplicationArticleOutResponse>> getAllByArticleOut(GetAllRequestParams requestParams) {
        return ResponseEntity.ok(service.getAllByArticleOut(requestParams));
    }

    @DeleteMapping("outcome-by-article/{id}")
    public ResponseEntity deleteOutcomeArticle(@PathVariable Long id) {
        service.deleteById(id);
        return ResponseEntity.noContent().build();
    }


    @PostMapping("outcome-transfer-warehouse")
    public ResponseEntity transferMoneyToWarehouse(@Valid @RequestBody ApplicationMoneyTransferRequest applicationRequest) {
        var savedId = service.createMoneyTransfer(applicationRequest);

        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(savedId)
                .toUri();
        return ResponseEntity.created(location).build();
    }


    @DeleteMapping("outcome-transfer-warehouse/{id}")
    public ResponseEntity deleteTransferMoneyToWarehouse(@PathVariable Long id) {
        service.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("outcome-transfer-warehouse")
    public ResponseEntity<Page<ApplicationMoneyTransferResponse>> getAllByMoneyTransfer(GetAllRequestParams requestParams) {
        return ResponseEntity.ok(service.getAllByMoneyTransfer(requestParams));
    }

    @GetMapping("cargo-issues")
    public ResponseEntity<Page<ApplicationCargoIssueResponse>> getAllByCargoIssue(GetAllRequestParams requestParams) {
        return ResponseEntity.ok(service.getAllByCargoIssue(requestParams));
    }

    @GetMapping("cargo-issues/{id}")
    public ResponseEntity<ApplicationCargoIssueResponse> getAllByCargoIssueId(@PathVariable Long id) {
        return ResponseEntity.ok(service.getAllByCargoIssueId(id));
    }

    @DeleteMapping("cargo-issues/{id}")
    public ResponseEntity<ApplicationCargoIssueResponse> deleteCargoIssueById(@PathVariable Long id) {
        service.deleteCargoIssueById(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("{id}/image/upload")
    public ResponseEntity<String> uploadImage(@RequestParam("file") MultipartFile file, @PathVariable Long id) {
        return ResponseEntity.ok(service.uploadImage(file, id));
    }

    @GetMapping("image/load/{name}")
    public ResponseEntity<Resource> loadImage(@PathVariable("name") String name) {
        var file = service.loadImage(name);
        return ResponseEntity
                .ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"$name\"")
                .body(file);
    }

    @PutMapping("cargo-issue/{id}/credit")
    public ResponseEntity credit(@PathVariable Long id) {
        service.credit(id);
        return ResponseEntity.accepted().build();
    }

    @PutMapping("{id}/admin-approval")
    public ResponseEntity adminApproval(@PathVariable Long id) {
        service.adminApproval(id);
        return ResponseEntity.accepted().build();
    }

    @PostMapping("road-and-driver")
    public ResponseEntity<ApplicationRoadAndDriverProjection> createRoadAndDriverApplication(@RequestBody ApplicationRoadAndDriverRequest request) {
        return ResponseEntity.ok(service.createRoadAndDriverApplication(request));
    }

    @PutMapping("road-and-driver/{id}")
    public ResponseEntity<ApplicationRoadAndDriverProjection> confirmRoadAndDriverApplication(@PathVariable Long id) {
        return ResponseEntity.ok(service.confirmRoadAndDriverApplication(id));
    }

    @GetMapping("road-and-driver")
    public ResponseEntity<Page<ApplicationRoadAndDriverProjection>> getAllRoadAndDriverApplication(GetAllRequestParams requestParams) {
        return ResponseEntity.ok(service.getAllApplicationRoadAndDriver(requestParams));
    }

    @DeleteMapping("road-and-driver/{applicationId}")
    public ResponseEntity deleteRoadAndDriverApplication(@PathVariable Long applicationId) {
        service.deleteApplicationRoadAndDriver(applicationId);
        return ResponseEntity.ok().build();
    }

}
