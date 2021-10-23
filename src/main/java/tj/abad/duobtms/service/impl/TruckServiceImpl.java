package tj.abad.duobtms.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tj.abad.duobtms.database.model.Truck;
import tj.abad.duobtms.database.projection.TruckProjection;
import tj.abad.duobtms.database.repository.TruckRepository;
import tj.abad.duobtms.dto.TruckDto;
import tj.abad.duobtms.exception.ConflictToDeleteException;
import tj.abad.duobtms.exception.DuplicateException;
import tj.abad.duobtms.exception.EntityNotFoundException;
import tj.abad.duobtms.exception.TrackExistOnRoadException;
import tj.abad.duobtms.mapper.TruckMapper;
import tj.abad.duobtms.request.GetAllRequestParams;
import tj.abad.duobtms.response.TruckForRoadResponse;
import tj.abad.duobtms.response.TruckResponse;
import tj.abad.duobtms.service.TruckService;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;


@RequiredArgsConstructor
@Service
public class TruckServiceImpl implements TruckService {

    private final TruckRepository repository;
    private final TruckMapper truckMapper;

    @Transactional
    @Override
    public TruckDto create(TruckDto truckDto) throws Exception {
        detachDriverAndTrailerOfExistingTruck(truckDto);

        var truck = truckMapper.toTruckEntity(truckDto);
        truck.setResidueOfTank(BigDecimal.ZERO);
        try {
            return truckMapper.toTruckDto(repository.save(truck));
        } catch (DataIntegrityViolationException e) {
            throw new DuplicateException(null, truckDto.getNumber(), null);
        }
    }

    @Transactional
    @Override
    public TruckDto update(Long id, TruckDto truckDto) throws Exception {
        var oldTruck = repository.findById(id).orElseThrow(() -> new EntityNotFoundException("Truck with this " + id + " not found"));

        if (existInRoad(oldTruck))
            throw new TrackExistOnRoadException("Машина " + oldTruck.getNumber() + " находится в активном рейсе!");

        detachDriverAndTrailerOfExistingTruck(truckDto);

        try {
            return truckMapper.toTruckDto(repository.save(truckMapper.applyTruck(truckDto, oldTruck)));
        } catch (DataIntegrityViolationException e) {
            throw new DuplicateException(null, truckDto.getNumber(), null);
        }
    }

    @Override
    public Optional<TruckDto> getById(Long id) {
        return repository.findById(id).map(truckMapper::toTruckDto);
    }

    @Override
    public void delete(Long id) throws ConflictToDeleteException {
        var truck = repository.getById(id);
        if (existInRoad(truck))
            throw new ConflictToDeleteException(truck.getNumber(), "имеет активный рейс");
        repository.deleteById(id);
    }

    @Override
    public Page<TruckResponse> getAll(GetAllRequestParams requestParams) {
        var trucks = repository.findAll(requestParams.page());
        return trucks.map(truckMapper::toTruckResponse);
    }

    @Override
    public List<TruckProjection> getAll() {
        return repository.getAll();
    }

    private void detachDriverAndTrailerOfExistingTruck(TruckDto truckDto) throws ConflictToDeleteException {
        var truckExistWithDriver = (truckDto.getDriverId() != null) ? repository.findByDriverId(truckDto.getDriverId()) : null;
        var truckExistWithTrailer = (truckDto.getTrailerId() != null) ? repository.findByTrailerId(truckDto.getTrailerId()) : null;

        if (truckExistWithDriver != null) {
            if (existInRoad(truckExistWithDriver))
                throw new TrackExistOnRoadException("Водител машины " + truckExistWithDriver.getNumber() + " в активном рейсе!");
            truckExistWithDriver.setDriver(null);
            repository.save(truckExistWithDriver);
        }

        if (truckExistWithTrailer != null) {
            if (existInRoad(truckExistWithTrailer))
                throw new TrackExistOnRoadException("Прицеп машины " + truckExistWithDriver.getNumber() + " находится в активном рейсе!");

            truckExistWithTrailer.setTrailer(null);
            repository.save(truckExistWithTrailer);
        }
    }

    public List<TruckForRoadResponse> getAllActiveTrucks() {
        return repository.getAllByDriverNotNullAndRoadsStatusIsFalse();
    }

    private boolean existInRoad(Truck truck) {
        return !truck.getRoads().isEmpty() && truck.getRoads().stream().anyMatch(e -> !e.isStatus());
    }

}
