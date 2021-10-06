package tj.abad.duobtms.service;

import org.springframework.core.io.Resource;
import org.springframework.data.domain.Page;
import org.springframework.web.multipart.MultipartFile;
import tj.abad.duobtms.request.*;
import tj.abad.duobtms.response.IncomeApplicationArticleResponse;
import tj.abad.duobtms.response.IncomeApplicationBalanceClientResponse;
import tj.abad.duobtms.response.OutcomeApplicationResponse;
import tj.abad.duobtms.response.OutcomeApplicationTransferWarehouseResponse;

public interface ApplicationService {

    Long incomeClientBalance(IncomeApplicationBalanceClientRequest applicationRequest);

    Page<IncomeApplicationBalanceClientResponse> getAllIncomeApplicationBalanceClient(GetAllRequestParams requestParams);

    Page<IncomeApplicationArticleResponse> getAllIncomeApplicationArticle(GetAllRequestParams requestParams);

    Page<OutcomeApplicationResponse> getAllOutcomeApplication(GetAllRequestParams requestParams);

    Page<OutcomeApplicationTransferWarehouseResponse> getAllOutcomeApplicationTransferWarehouse(GetAllRequestParams requestParams);

    void updateIncomeClientBalance(IncomeApplicationBalanceClientRequest applicationRequest, Long id);

    void updateIncomeByArticle(IncomeApplicationArticleRequest applicationRequest, Long id);

    void deleteApplicationById(Long id);

    Long incomeApplicationByArticle(IncomeApplicationArticleRequest applicationRequest);

    Long outcome(OutcomeApplicationRequest applicationRequest);

    Long outcomeTransferWarehouse(OutcomeApplicationTransferWarehouseRequest applicationRequest);

    void adminApproval(Long applicationId);

    String uploadImage(MultipartFile file, Long id);

    Resource loadImage(String fileName);

}
