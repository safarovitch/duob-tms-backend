package tj.abad.duobtms.service;

import org.springframework.core.io.Resource;
import org.springframework.data.domain.Page;
import org.springframework.web.multipart.MultipartFile;
import tj.abad.duobtms.request.GetAllRequestParams;
import tj.abad.duobtms.request.IncomeApplicationArticleRequest;
import tj.abad.duobtms.request.IncomeApplicationBalanceClientRequest;
import tj.abad.duobtms.request.OutcomeApplicationRequest;
import tj.abad.duobtms.response.IncomeApplicationArticleResponse;
import tj.abad.duobtms.response.IncomeApplicationBalanceClientResponse;
import tj.abad.duobtms.response.OutcomeApplicationResponse;

public interface ApplicationService {

    Long incomeClientBalance(IncomeApplicationBalanceClientRequest applicationRequest);

    Page<IncomeApplicationBalanceClientResponse> getAllIncomeApplicationBalanceClient(GetAllRequestParams requestParams);

    Page<IncomeApplicationArticleResponse> getAllIncomeApplicationArticle(GetAllRequestParams requestParams);

    Page<OutcomeApplicationResponse> getAllOutcomeApplication(GetAllRequestParams requestParams);

    void updateIncomeClientBalance(IncomeApplicationBalanceClientRequest applicationRequest, Long id);

    void updateIncomeByArticle(IncomeApplicationArticleRequest applicationRequest, Long id);

    void deleteIncomeApplicationById(Long id);

    void deleteOutcomeApplicationById(Long id);

    Long incomeApplicationByArticle(IncomeApplicationArticleRequest applicationRequest);

    Long outcome(OutcomeApplicationRequest applicationRequest);

    String uploadImage(MultipartFile file, Long id);

    Resource loadImage(String fileName);
}
