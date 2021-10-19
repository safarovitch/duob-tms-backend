package tj.abad.duobtms.service;


import org.springframework.data.domain.Page;
import tj.abad.duobtms.database.model.Driver;
import tj.abad.duobtms.database.projection.DriverOptionProjection;
import tj.abad.duobtms.exception.DuplicateException;
import tj.abad.duobtms.request.GetAllRequestParams;

import java.util.List;
import java.util.Optional;

public interface DriverService {

    Driver create(Driver driverDto) throws DuplicateException;

    Optional<Driver> update(Long id, Driver driverDto) throws DuplicateException;

    void delete(Long id);

    Optional<Driver> getById(Long id);

    Page<Driver> getAll(GetAllRequestParams requestParams);

    List<DriverOptionProjection> getAll();
}
