package tj.abad.duobtms.service;


import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import tj.abad.duobtms.dto.DriverDto;
import tj.abad.duobtms.exception.DuplicateException;
import tj.abad.duobtms.request.GetAllRequestParams;

import java.util.Optional;

public interface DriverService {

    DriverDto create(DriverDto driverDto) throws DuplicateException;

    Optional<DriverDto> update(Long id, DriverDto driverDto) throws DuplicateException;

    void delete(Long id);

    Optional<DriverDto> getById(Long id);

    Page<DriverDto> getAll(GetAllRequestParams requestParams);
}
