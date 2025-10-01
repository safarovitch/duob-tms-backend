package tj.abad.duobtms.service;

import org.springframework.data.domain.Page;
import tj.abad.duobtms.database.projection.NotificationPrivatedResponse;
import tj.abad.duobtms.request.GetAllRequestParams;
import tj.abad.duobtms.request.NotificationRequest;
import tj.abad.duobtms.response.NotificationResponse;

public interface NotificationService {

    Page<NotificationPrivatedResponse> getAllForAdmin(GetAllRequestParams requestParams);

    Page<NotificationResponse>  getAllByClientId(GetAllRequestParams requestParams, Long clientId);

    void cargoArrival();

    void expiredCargoStorage();

    void privatedMessage(NotificationRequest request);
}
