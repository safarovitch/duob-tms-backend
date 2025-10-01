package tj.abad.duobtms.service;

import org.springframework.data.domain.Page;
import tj.abad.duobtms.database.model.TruckType;
import tj.abad.duobtms.database.projection.TruckTypeProjection;
import tj.abad.duobtms.exception.ConflictToDeleteException;
import tj.abad.duobtms.request.GetAllRequestParams;

import java.util.List;
import java.util.Optional;

public interface TruckTypeService {

    TruckType create(TruckType truckType);

    Optional<TruckType> update(Long id, TruckType truckType);

    void delete(Long id) throws ConflictToDeleteException;

    Optional<TruckType> getById(Long id);

    Page<TruckType> getAll(GetAllRequestParams requestParams);

    List<TruckTypeProjection> getAll();

}
