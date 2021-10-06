package tj.abad.duobtms.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tj.abad.duobtms.response.IncomeApplicationArticleResponse;
import tj.abad.duobtms.response.IncomeApplicationBalanceClientResponse;
import tj.abad.duobtms.response.OutcomeApplicationResponse;
import tj.abad.duobtms.response.OutcomeApplicationTransferWarehouseResponse;
import tj.abad.duobtms.service.MoneyTransactionService;

@RestController
@RequestMapping("money-transaction")
@RequiredArgsConstructor
public class MoneyTransactionController {
    private final MoneyTransactionService service;

    @GetMapping("fill-client-balance/{applicationId}")
    public ResponseEntity<IncomeApplicationBalanceClientResponse> fillClientBalance(@PathVariable Long applicationId) {
        return ResponseEntity.ok(service.fillClientBalance(applicationId));
    }

    @GetMapping("income-by-article/{applicationId}")
    public ResponseEntity<IncomeApplicationArticleResponse> incomeByArticle(@PathVariable Long applicationId) {
        return ResponseEntity.ok(service.incomeByArticle(applicationId));
    }

    @GetMapping("outcome-by-article/{applicationId}")
    public ResponseEntity<OutcomeApplicationResponse> outcomeByArticle(@PathVariable Long applicationId) {
        return ResponseEntity.ok(service.outcomeByArticle(applicationId));
    }
    @GetMapping("transfer-to-warehouse/{applicationId}")
    public ResponseEntity<OutcomeApplicationTransferWarehouseResponse> transferMoneyToWarehouse(@PathVariable Long applicationId) {
        return ResponseEntity.ok(service.incomeTransferWarehouse(applicationId));
    }

    @GetMapping("transfer-from-warehouse/{applicationId}")
    public ResponseEntity<OutcomeApplicationTransferWarehouseResponse> transferMoneyFromWarehouse(@PathVariable Long applicationId) {
        return ResponseEntity.ok(service.outcomeTransferToMoneyOnRoad(applicationId));
    }

    public ResponseEntity adminApproval(Long applicationId) {

    }

}
