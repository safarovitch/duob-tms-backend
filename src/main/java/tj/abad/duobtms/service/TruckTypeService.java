package tj.abad.duobtms.service;

import tj.abad.duobtms.database.model.TruckType;

import java.util.List;
import java.util.Optional;

public interface TruckTypeService {

    TruckType create(TruckType truckType);

    Optional<TruckType> update(Long id, TruckType truckType);

    void delete(Long id);

    Optional<TruckType> getById(Long id);

    List<TruckType> getAll();

}
