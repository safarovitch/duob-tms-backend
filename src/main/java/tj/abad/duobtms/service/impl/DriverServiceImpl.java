package tj.abad.duobtms.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import tj.abad.duobtms.database.model.Driver;
import tj.abad.duobtms.database.projection.DriverOptionProjection;
import tj.abad.duobtms.database.repository.DriverRepository;
import tj.abad.duobtms.exception.DuplicateException;
import tj.abad.duobtms.mapper.TruckMapper;
import tj.abad.duobtms.request.GetAllRequestParams;
import tj.abad.duobtms.service.DriverService;

import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
@Service
public class DriverServiceImpl implements DriverService {

    private final DriverRepository repository;
    private final TruckMapper truckMapper;

    @Override
    public Driver create(Driver driver) throws DuplicateException {

        try {
            return repository.save(driver);
        } catch (DataIntegrityViolationException e) {
            throw new DuplicateException(null, driver.getName(), null);
        }
    }

    @Override
    public Optional<Driver> update(Long id, Driver newDriver) throws DuplicateException {
        try {
            return repository.findById(id).map(driver -> repository.save(
                    truckMapper.applyTrailer(newDriver, driver)));
        } catch (DataIntegrityViolationException e) {
            throw new DuplicateException(null, null, newDriver.getName());
        }
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }

    @Override
    public Optional<Driver> getById(Long id) {
        return repository.findById(id);
    }

    @Override
    public Page<Driver> getAll(GetAllRequestParams requestParams) {
        return repository.findAll(requestParams.page());
    }

    @Override
    public List<DriverOptionProjection> getAll() {
        return repository.findAllProjectedBy(DriverOptionProjection.class);
    }
}
