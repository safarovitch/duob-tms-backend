package tj.abad.duobtms.service;

import tj.abad.duobtms.response.ApplicationClientBalanceResponse;
import tj.abad.duobtms.response.ApplicationMoneyTransferResponse;
import tj.abad.duobtms.response.application.ApplicationCargoIssueResponse;
import tj.abad.duobtms.response.application.ApplicationResponse;

public interface MoneyTransactionService {

    ApplicationClientBalanceResponse transactionClientBalance(Long applicationId);

    ApplicationResponse transactionByArticle(Long applicationId);

    ApplicationMoneyTransferResponse transactionMoneyTransferOnRoad(Long applicationId);

    ApplicationMoneyTransferResponse transactionMoneyTransferDelivered(Long applicationId);

    ApplicationCargoIssueResponse transactionCargoIssue(Long applicationId);

    boolean checkUserBelongWarehouse(Long applicationId);
}
