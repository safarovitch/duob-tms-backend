package tj.abad.duobtms.service;

import tj.abad.duobtms.database.model.User;
import tj.abad.duobtms.request.GetAllRequestParams;
import tj.abad.duobtms.request.RequestIncomeFuel;
import tj.abad.duobtms.request.RequestOutcomeFuel;
import tj.abad.duobtms.request.RequestTransfusionFuel;
import tj.abad.duobtms.response.FuelTransactionResponse;

import java.util.List;

public interface FuelTransactionService {
    void income(RequestIncomeFuel incomeFuel, User employee);

    void outcome(RequestOutcomeFuel outcomeFuel, User employee);

    void transfusion(RequestTransfusionFuel transfusionFuel, User employee);

    List<FuelTransactionResponse> getFuelTransaction(GetAllRequestParams requestParams, User employee);
}
