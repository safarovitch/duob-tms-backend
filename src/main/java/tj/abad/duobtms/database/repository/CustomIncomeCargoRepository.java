package tj.abad.duobtms.database.repository;

import tj.abad.duobtms.request.GetAllRequestParams;
import tj.abad.duobtms.response.TotalCargoResponse;

public interface CustomIncomeCargoRepository {
    TotalCargoResponse getTotalOfCargos(GetAllRequestParams requestParams);
}
