package tj.abad.duobtms.service;

import tj.abad.duobtms.response.IncomeApplicationArticleResponse;
import tj.abad.duobtms.response.IncomeApplicationBalanceClientResponse;
import tj.abad.duobtms.response.OutcomeApplicationResponse;
import tj.abad.duobtms.response.OutcomeApplicationTransferWarehouseResponse;

public interface MoneyTransactionService {

    IncomeApplicationBalanceClientResponse fillClientBalance(Long applicationId);

    IncomeApplicationArticleResponse incomeByArticle(Long applicationId);

    OutcomeApplicationResponse outcomeByArticle(Long applicationId);

    OutcomeApplicationTransferWarehouseResponse incomeTransferWarehouse(Long applicationId);

    OutcomeApplicationTransferWarehouseResponse outcomeTransferToMoneyOnRoad(Long applicationId);

    boolean checkUserBelongWarehouse(Long applicationId);
}
