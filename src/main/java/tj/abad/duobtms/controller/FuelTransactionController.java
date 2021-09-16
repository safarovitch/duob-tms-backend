package tj.abad.duobtms.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import tj.abad.duobtms.request.GetAllRequestParams;
import tj.abad.duobtms.request.RequestIncomeFuel;
import tj.abad.duobtms.request.RequestOutcomeFuel;
import tj.abad.duobtms.request.RequestTransfusionFuel;
import tj.abad.duobtms.response.FuelBalanceResponse;
import tj.abad.duobtms.response.FuelTransactionResponse;
import tj.abad.duobtms.security.UserDetailsAdapter;
import tj.abad.duobtms.service.FuelTransactionService;

import javax.validation.Valid;

@RestController
@RequestMapping("fuels")
@RequiredArgsConstructor
public class FuelTransactionController {
    private final FuelTransactionService fuelTransactionService;

    @GetMapping("/transactions")
    public ResponseEntity<Page<FuelTransactionResponse>> getAllTransactions(GetAllRequestParams requestParams,
                                                                            @AuthenticationPrincipal UserDetailsAdapter userDetails) {
        var result = fuelTransactionService.getFuelTransactions(requestParams, userDetails.getUser());
        return ResponseEntity.ok(result);
    }

    @PostMapping("income")
    public ResponseEntity income(@Valid @RequestBody RequestIncomeFuel incomeFuel,
                                 @AuthenticationPrincipal UserDetailsAdapter userDetails) {
        fuelTransactionService.income(incomeFuel, userDetails.getUser());
        return ResponseEntity.noContent().build();
    }

    @PostMapping("transfusion")
    private ResponseEntity transfusion(@Valid @RequestBody RequestTransfusionFuel transfusionFuel,
                                       @AuthenticationPrincipal UserDetailsAdapter userDetails) {
        fuelTransactionService.transfusion(transfusionFuel, userDetails.getUser());
        return ResponseEntity.noContent().build();
    }

    @PostMapping("outcome")
    private ResponseEntity outcome(@Valid @RequestBody RequestOutcomeFuel outcomeFuel,
                                   @AuthenticationPrincipal UserDetailsAdapter userDetails) {
        fuelTransactionService.outcome(outcomeFuel, userDetails.getUser());
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/total-balance")
    private ResponseEntity<FuelBalanceResponse> totalBalance() {
        return ResponseEntity.ok(fuelTransactionService.getTotalBalance());
    }
}
