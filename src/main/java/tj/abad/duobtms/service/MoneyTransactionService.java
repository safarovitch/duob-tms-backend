package tj.abad.duobtms.service;

public interface MoneyTransactionService {

    void fillClientBalance(Long applicationId);

    void incomeByArticle(Long applicationId);

    void outcomeByArticle(Long applicationId);
}
