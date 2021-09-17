package tj.abad.duobtms.service;

import org.springframework.data.domain.Page;
import tj.abad.duobtms.database.projectoin.TruckProjection;
import tj.abad.duobtms.dto.TruckDto;
import tj.abad.duobtms.exception.ConflictToDeleteException;
import tj.abad.duobtms.exception.DuplicateException;
import tj.abad.duobtms.request.GetAllRequestParams;

import java.util.List;
import java.util.Optional;

public interface TruckService {

    TruckDto create(TruckDto truckDto) throws DuplicateException;

    Optional<TruckDto> update(Long id, TruckDto truckDto) throws DuplicateException;

    Optional<TruckDto> getById(Long id);

    void delete(Long id) throws ConflictToDeleteException;

    Page<TruckDto> getAll(GetAllRequestParams requestParams);

    List<TruckProjection> getAll();
}
