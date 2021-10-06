package tj.abad.duobtms.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.core.io.Resource;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import tj.abad.duobtms.request.*;
import tj.abad.duobtms.response.IncomeApplicationArticleResponse;
import tj.abad.duobtms.response.IncomeApplicationBalanceClientResponse;
import tj.abad.duobtms.response.OutcomeApplicationResponse;
import tj.abad.duobtms.response.OutcomeApplicationTransferWarehouseResponse;
import tj.abad.duobtms.service.ApplicationService;

import java.net.URI;

@RequiredArgsConstructor
@RestController
@RequestMapping("applications")
public class ApplicationController {

    private final ApplicationService service;

    @PostMapping("income-client-balance")
    public ResponseEntity incomeClientBalance(@RequestBody IncomeApplicationBalanceClientRequest inAppBalanceClientRequest) {
        var savedId = service.incomeClientBalance(inAppBalanceClientRequest);

        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(savedId)
                .toUri();
        return ResponseEntity.created(location).build();
    }

    @PutMapping("income-client-balance/{id}")
    public ResponseEntity updateIncomeClientBalance(@RequestBody IncomeApplicationBalanceClientRequest inAppBalanceClientRequest,
                                                    @PathVariable Long id) {
        service.updateIncomeClientBalance(inAppBalanceClientRequest, id);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("income-client-balance/{id}")
    public ResponseEntity deleteIncomeClientBalance(@PathVariable Long id) {
        service.deleteApplicationById(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("income-client-balance")
    public ResponseEntity<Page<IncomeApplicationBalanceClientResponse>> getAllIncomeClientBalance(GetAllRequestParams requestParams) {
        return ResponseEntity.ok(service.getAllIncomeApplicationBalanceClient(requestParams));
    }

    @PostMapping("income-by-article")
    public ResponseEntity incomeByArticle(@RequestBody IncomeApplicationArticleRequest incomeApplicationArticleRequest) {
        var savedId = service.incomeApplicationByArticle(incomeApplicationArticleRequest);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(savedId)
                .toUri();
        return ResponseEntity.created(location).build();
    }

    @PutMapping("income-by-article/{id}")
    public ResponseEntity updateIncomeByArticle(@RequestBody IncomeApplicationArticleRequest incomeApplicationArticleRequest,
                                                @PathVariable Long id) {
        service.updateIncomeByArticle(incomeApplicationArticleRequest, id);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("income-by-article/{id}")
    public ResponseEntity deleteIncomeArticle(@PathVariable Long id) {
        service.deleteApplicationById(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("income-by-article")
    public ResponseEntity<Page<IncomeApplicationArticleResponse>> getAllIncomeArticle(GetAllRequestParams requestParams) {
        return ResponseEntity.ok(service.getAllIncomeApplicationArticle(requestParams));
    }

    @PostMapping("outcome-by-article")
    public ResponseEntity outcome(@RequestBody OutcomeApplicationRequest outcomeApplicationRequest) {
        var savedId = service.outcome(outcomeApplicationRequest);

        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(savedId)
                .toUri();
        return ResponseEntity.created(location).build();
    }

    @DeleteMapping("outcome-by-article/{id}")
    public ResponseEntity deleteOutcomeArticle(@PathVariable Long id) {
        service.deleteApplicationById(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("outcome-by-article")
    public ResponseEntity<Page<OutcomeApplicationResponse>> getAllOutcome(GetAllRequestParams requestParams) {
        return ResponseEntity.ok(service.getAllOutcomeApplication(requestParams));
    }

    @PostMapping("outcome-transfer-warehouse")
    public ResponseEntity transferMoneyToWarehouse(@RequestBody OutcomeApplicationTransferWarehouseRequest applicationTransferWarehouse) {
        var savedId = service.outcomeTransferWarehouse(applicationTransferWarehouse);

        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(savedId)
                .toUri();
        return ResponseEntity.created(location).build();
    }

    @DeleteMapping("outcome-transfer-warehouse/{id}")
    public ResponseEntity deleteTransferMoneyToWarehouse(@PathVariable Long id) {
        service.deleteApplicationById(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("outcome-transfer-warehouse")
    public ResponseEntity<Page<OutcomeApplicationTransferWarehouseResponse>> getAllTransferMoneyToWarehouse(GetAllRequestParams requestParams) {
        return ResponseEntity.ok(service.getAllOutcomeApplicationTransferWarehouse(requestParams));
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
    @PutMapping("admin-approval")
    public ResponseEntity adminApproval(Long applicationId) {
        service.adminApproval(applicationId);
        return ResponseEntity.accepted().build();
    }
}
