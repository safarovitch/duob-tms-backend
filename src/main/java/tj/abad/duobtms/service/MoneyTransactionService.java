package tj.abad.duobtms.service;

import tj.abad.duobtms.response.IncomeApplicationArticleResponse;
import tj.abad.duobtms.response.IncomeApplicationBalanceClientResponse;
import tj.abad.duobtms.response.OutcomeApplicationResponse;

public interface MoneyTransactionService {

    IncomeApplicationBalanceClientResponse fillClientBalance(Long applicationId);

    IncomeApplicationArticleResponse incomeByArticle(Long applicationId);

    OutcomeApplicationResponse outcomeByArticle(Long applicationId);
}
