package tj.abad.duobtms.service;

import org.springframework.core.io.Resource;
import org.springframework.data.domain.Page;
import org.springframework.web.multipart.MultipartFile;
import tj.abad.duobtms.database.projection.ApplicationRoadAndDriverProjection;
import tj.abad.duobtms.database.projection.TotalTransactionProjection;
import tj.abad.duobtms.request.GetAllRequestParams;
import tj.abad.duobtms.request.application.*;
import tj.abad.duobtms.response.ApplicationArticleInResponse;
import tj.abad.duobtms.response.ApplicationArticleOutResponse;
import tj.abad.duobtms.response.ApplicationClientBalanceResponse;
import tj.abad.duobtms.response.ApplicationMoneyTransferResponse;
import tj.abad.duobtms.response.application.ApplicationCargoIssueResponse;
import tj.abad.duobtms.response.application.ApplicationCargoIssueSyncResponse;

import java.text.ParseException;
import java.time.LocalDateTime;
import java.util.List;

public interface ApplicationService {

    Long createClientBalance(ApplicationClientBalanceRequest applicationRequest);

    void updateClientBalance(Long id, ApplicationClientBalanceRequest applicationRequest);

    Long createByArticleIn(ApplicationArticleInRequest applicationRequest);

    Long createByArticleOut(ApplicationArticleOutRequest applicationRequest);

    Long createMoneyTransfer(ApplicationMoneyTransferRequest applicationRequest);

    Long createCargoIssue(ApplicationCargoIssueRequest applicationRequest);

    String updateApplicationCargoIssue(ApplicationCargoIssueRequest applicationRequest);

    void updateByArticleIn(Long id, ApplicationArticleInRequest applicationRequest);

    void deleteById(Long id);

    void deleteCargoIssueById(Long id);

    void adminApproval(Long applicationId);

    void credit(Long applicationId);

    Page<ApplicationClientBalanceResponse> getAllByClientBalance(GetAllRequestParams requestParams);

    Page<ApplicationArticleInResponse> getAllByArticleIn(GetAllRequestParams requestParams);

    Page<ApplicationArticleOutResponse> getAllByArticleOut(GetAllRequestParams requestParams);

    Page<ApplicationMoneyTransferResponse> getAllByMoneyTransfer(GetAllRequestParams requestParams);

    Page<ApplicationCargoIssueResponse> getAllByCargoIssue(GetAllRequestParams requestParams);

    List<ApplicationCargoIssueSyncResponse> getAllByCargoIssueAndSyncDate(Long syncDate);

    ApplicationCargoIssueResponse getAllByCargoIssueId(Long id);

    String uploadImage(MultipartFile file, Long id);

    Resource loadImage(String fileName);

    ApplicationRoadAndDriverProjection createRoadAndDriverApplication(ApplicationRoadAndDriverRequest request);

    ApplicationRoadAndDriverProjection confirmRoadAndDriverApplication(Long applicationId);

    Page<ApplicationRoadAndDriverProjection> getAllApplicationRoadAndDriver(GetAllRequestParams requestParams) ;

    void deleteApplicationRoadAndDriver(Long applicationId);

    TotalTransactionProjection getTotalBalance(String type, Long inWarehouse, LocalDateTime from, LocalDateTime to);
}
