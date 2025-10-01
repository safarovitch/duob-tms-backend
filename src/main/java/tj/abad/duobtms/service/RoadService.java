package tj.abad.duobtms.service;

import org.springframework.data.domain.Page;
import tj.abad.duobtms.database.projection.RoadWithBalanceResponse;
import tj.abad.duobtms.dto.RoadDto;
import tj.abad.duobtms.exception.MoneyOrCargoBalanceOnRoadExistException;
import tj.abad.duobtms.request.GetAllRequestParams;
import tj.abad.duobtms.response.RoadIncomeCargosProjection;
import tj.abad.duobtms.response.RoadProjection;
import tj.abad.duobtms.response.TotalCargoResponse;

import java.util.List;

public interface RoadService {
    RoadDto save(RoadDto dto);

    RoadDto update(RoadDto dto, int part);

    void delete(Long roadId);

    Page<RoadProjection> getAll(GetAllRequestParams requestParams);

    RoadProjection getById(Long id);

    Page<RoadIncomeCargosProjection> getAllIncomeCargosById(Long id, GetAllRequestParams requestParams);

    TotalCargoResponse getTotalOfCargo(Long id, GetAllRequestParams requestParams);

    List<RoadWithBalanceResponse> getRoadWithBalance();

    void closeRoad(Long id) throws MoneyOrCargoBalanceOnRoadExistException;
}
