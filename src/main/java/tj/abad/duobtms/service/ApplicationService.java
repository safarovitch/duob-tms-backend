package tj.abad.duobtms.service;

import org.springframework.core.io.Resource;
import org.springframework.data.domain.Page;
import org.springframework.web.multipart.MultipartFile;
import tj.abad.duobtms.request.GetAllRequestParams;
import tj.abad.duobtms.request.application.ApplicationArticleInRequest;
import tj.abad.duobtms.request.application.ApplicationArticleOutRequest;
import tj.abad.duobtms.request.application.ApplicationClientBalanceRequest;
import tj.abad.duobtms.request.application.ApplicationMoneyTransferRequest;
import tj.abad.duobtms.response.ApplicationArticleInResponse;
import tj.abad.duobtms.response.ApplicationArticleOutResponse;
import tj.abad.duobtms.response.ApplicationClientBalanceResponse;
import tj.abad.duobtms.response.ApplicationMoneyTransferResponse;

public interface ApplicationService {

    Long createClientBalance(ApplicationClientBalanceRequest applicationRequest);

    void updateClientBalance(Long id, ApplicationClientBalanceRequest applicationRequest);

    Long createByArticleIn(ApplicationArticleInRequest applicationRequest);

    Long createByArticleOut(ApplicationArticleOutRequest applicationRequest);

    Long createMoneyTransfer(ApplicationMoneyTransferRequest applicationRequest);

//    Long createApplicationCargoIssue(ApplicationCargoIssueRequest applicationRequest);

    void updateByArticleIn(Long id, ApplicationArticleInRequest applicationRequest);

    void deleteById(Long id);

    void adminApproval(Long applicationId);

    Page<ApplicationClientBalanceResponse> getAllByClientBalance(GetAllRequestParams requestParams);

    Page<ApplicationArticleInResponse> getAllByArticleIn(GetAllRequestParams requestParams);

    Page<ApplicationArticleOutResponse> getAllByArticleOut(GetAllRequestParams requestParams);

    Page<ApplicationMoneyTransferResponse> getAllByMoneyTransfer(GetAllRequestParams requestParams);

    String uploadImage(MultipartFile file, Long id);

    Resource loadImage(String fileName);

}
