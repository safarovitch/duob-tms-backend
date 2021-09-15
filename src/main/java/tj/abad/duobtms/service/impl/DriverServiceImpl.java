package tj.abad.duobtms.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import tj.abad.duobtms.database.repository.DriverRepository;
import tj.abad.duobtms.dto.DriverDto;
import tj.abad.duobtms.exception.DuplicateException;
import tj.abad.duobtms.mapper.DriverMapper;
import tj.abad.duobtms.request.GetAllRequestParams;
import tj.abad.duobtms.service.DriverService;

import java.util.Optional;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@Service
public class DriverServiceImpl implements DriverService {

    private final DriverRepository driverRepository;
    private final DriverMapper driverMapper;

    @Override
    public DriverDto create(DriverDto driverDto) throws DuplicateException {

        var driver = driverMapper.driverDtoToDriver(driverDto);
        try {
            driverRepository.save(driver);
            return driverMapper.driverToDriverDto(driver);
        } catch (DataIntegrityViolationException e) {
            throw new DuplicateException(null, null, driverDto.getName());
        }
    }

    @Override
    public Optional<DriverDto> update(Long id, DriverDto driverDto) throws DuplicateException {
        try {
            return driverRepository.findById(id).map(driver -> {
                driver.apply(driverMapper.driverDtoToDriver(driverDto));
                return driverMapper.driverToDriverDto(driverRepository.save(driver));
            });
        } catch (DataIntegrityViolationException e) {
            throw new DuplicateException(null, null, driverDto.getName());
        }
    }

    @Override
    public void delete(Long id) {
        driverRepository.deleteById(id);
    }

    @Override
    public Optional<DriverDto> getById(Long id) {
        return driverRepository.findById(id).map(driverMapper::driverToDriverDto);
    }

    @Override
    public Page<DriverDto> getAll(GetAllRequestParams requestParams) {
        var drivers = driverRepository.findAll(requestParams.page());
        return drivers.map(driverMapper::driverToDriverDto);
    }
}
