package tj.abad.duobtms.service;

import org.springframework.data.domain.Page;
import tj.abad.duobtms.database.projection.ClientCreditHistoryProjection;
import tj.abad.duobtms.database.projection.ClientCreditProjection;
import tj.abad.duobtms.request.ClientCreditRequest;
import tj.abad.duobtms.request.GetAllRequestParams;

import java.util.List;

public interface ClientCreditService {
    ClientCreditProjection create(ClientCreditRequest request);

    ClientCreditProjection update(ClientCreditRequest request);

    void debtRepayment(ClientCreditRequest request);

    void delete(Long clientCreditId);

    void adminApproval(Long clientCreditId);

    void cashierApproval(Long clientCreditId);

    Page<ClientCreditProjection> getAll(Long clientId, GetAllRequestParams requestParams);
    Page<ClientCreditProjection> getAll(GetAllRequestParams requestParams);

    List<ClientCreditHistoryProjection> getHistoryById(Long parentId);
}
