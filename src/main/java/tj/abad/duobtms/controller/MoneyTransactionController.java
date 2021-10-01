package tj.abad.duobtms.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tj.abad.duobtms.service.MoneyTransactionService;

@RestController
@RequestMapping("money-transaction")
@RequiredArgsConstructor
public class MoneyTransactionController {
    private final MoneyTransactionService service;

    @GetMapping("fill-client-balance/{applicationId}")
    public ResponseEntity fillClientBalance(@PathVariable Long applicationId) {
        service.fillClientBalance(applicationId);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("income-by-article/{applicationId}")
    public ResponseEntity incomeByArticle(@PathVariable Long applicationId) {
        service.incomeByArticle(applicationId);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("outcome-by-article/{applicationId}")
    public ResponseEntity outcomeByArticle(@PathVariable Long applicationId) {
        service.outcomeByArticle(applicationId);
        return ResponseEntity.noContent().build();
    }
}
