package tj.abad.duobtms.service;

import tj.abad.duobtms.request.*;

public interface ApplicationService {

    Long createClientBalance(ApplicationClientBalanceRequest applicationRequest);

    /*Long incomeApplicationByArticle(IncomeApplicationArticleRequest applicationRequest);

    Long outcome(OutcomeApplicationRequest applicationRequest);

    Long outcomeTransferWarehouse(OutcomeApplicationTransferWarehouseRequest applicationRequest);

    Long createApplicationCargoIssue(ApplicationCargoIssueRequest applicationRequest);

    void updateIncomeClientBalance(ApplicationClientBalanceRequest applicationRequest, Long id);

    void updateIncomeByArticle(IncomeApplicationArticleRequest applicationRequest, Long id);

    void deleteApplicationById(Long id);

    void adminApproval(Long applicationId);

    Page<IncomeApplicationBalanceClientResponse> getAllIncomeApplicationBalanceClient(GetAllRequestParams requestParams);

    Page<IncomeApplicationArticleResponse> getAllIncomeApplicationArticle(GetAllRequestParams requestParams);

    Page<OutcomeApplicationResponse> getAllOutcomeApplication(GetAllRequestParams requestParams);

    Page<OutcomeApplicationTransferWarehouseResponse> getAllOutcomeApplicationTransferWarehouse(GetAllRequestParams requestParams);


    String uploadImage(MultipartFile file, Long id);

    Resource loadImage(String fileName);*/

}
