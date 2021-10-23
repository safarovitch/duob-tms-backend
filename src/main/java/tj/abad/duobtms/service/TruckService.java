package tj.abad.duobtms.service;

import org.springframework.data.domain.Page;
import tj.abad.duobtms.database.projection.TruckProjection;
import tj.abad.duobtms.dto.TruckDto;
import tj.abad.duobtms.exception.ConflictToDeleteException;
import tj.abad.duobtms.request.GetAllRequestParams;
import tj.abad.duobtms.response.TruckForRoadResponse;
import tj.abad.duobtms.response.TruckResponse;

import java.util.List;
import java.util.Optional;

public interface TruckService {

    TruckDto create(TruckDto truckDto) throws Exception;

    TruckDto update(Long id, TruckDto truckDto) throws Exception;

    Optional<TruckDto> getById(Long id);

    void delete(Long id) throws ConflictToDeleteException;

    Page<TruckResponse> getAll(GetAllRequestParams requestParams);

    List<TruckProjection> getAll();

    List<TruckForRoadResponse> getAllActiveTrucks();
}
