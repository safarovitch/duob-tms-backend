package tj.abad.duobtms.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tj.abad.duobtms.database.model.RoadStatus;
import tj.abad.duobtms.database.model.Truck;
import tj.abad.duobtms.database.projection.TruckProjection;
import tj.abad.duobtms.database.repository.RoadRepository;
import tj.abad.duobtms.database.repository.TruckRepository;
import tj.abad.duobtms.dto.TruckDto;
import tj.abad.duobtms.exception.ConflictToDeleteException;
import tj.abad.duobtms.exception.DuobTmsException;
import tj.abad.duobtms.exception.TruckExistOnRoadException;
import tj.abad.duobtms.mapper.TruckMapper;
import tj.abad.duobtms.request.GetAllRequestParams;
import tj.abad.duobtms.response.TruckForRoadResponse;
import tj.abad.duobtms.response.TruckResponse;
import tj.abad.duobtms.service.TruckService;

import javax.persistence.EntityNotFoundException;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;


@RequiredArgsConstructor
@Service
public class TruckServiceImpl implements TruckService {

    private final TruckRepository repository;
    private final TruckMapper truckMapper;
    private final RoadRepository roadRepository;

    @Transactional
    @Override
    public TruckDto create(TruckDto truckDto) throws DuobTmsException {
        detachDriverAndTrailerOfExistingTruck(truckDto);

        var truck = truckMapper.toTruckEntity(truckDto);
        truck.setResidueOfTank(BigDecimal.ZERO);
        try {
            return truckMapper.toTruckDto(repository.save(truck));
        } catch (DataIntegrityViolationException e) {
            throw new DuplicateKeyException(truckDto.getNumber());
        }
    }

    @Transactional
    @Override
    public TruckDto update(Long id, TruckDto truckDto) throws DuobTmsException {
        var oldTruck = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Машина с номером " + truckDto.getNumber() + " не найден"));
        if (existInRoad(oldTruck))
            throw new TruckExistOnRoadException("Машина с номером" + oldTruck.getNumber() + " находится в активном рейсе!");

        detachDriverAndTrailerOfExistingTruck(truckDto);
        try {
            return truckMapper.toTruckDto(repository.save(truckMapper.applyTruck(truckDto, oldTruck)));
        } catch (DataIntegrityViolationException e) {
            throw new DuplicateKeyException(truckDto.getNumber());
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
            throw new ConflictToDeleteException(truck.getNumber() + " имеет активный рейс");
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

    private void detachDriverAndTrailerOfExistingTruck(TruckDto truckDto) throws TruckExistOnRoadException {
        var truckExistWithDriver = (truckDto.getDriverId() != null) ? repository.findByDriverId(truckDto.getDriverId()) : null;
        var truckExistWithTrailer = (truckDto.getTrailerId() != null) ? repository.findByTrailerId(truckDto.getTrailerId()) : null;

        if (truckExistWithDriver != null) {
            if (existInRoad(truckExistWithDriver))
                throw new TruckExistOnRoadException("Водител машины " + truckExistWithDriver.getNumber() + " в активном рейсе!");
            truckExistWithDriver.setDriver(null);
            repository.save(truckExistWithDriver);
        }

        if (truckExistWithTrailer != null) {
            if (existInRoad(truckExistWithTrailer))
                throw new TruckExistOnRoadException("Прицеп машины " + truckExistWithDriver.getNumber() + " находится в активном рейсе!");

            truckExistWithTrailer.setTrailer(null);
            repository.save(truckExistWithTrailer);
        }
    }

    public List<TruckForRoadResponse> getAllActiveTrucks() {
        return repository.getAllByDriverNotNullAndRoadsStatusIsFalse();
    }

    private boolean existInRoad(Truck truck) {
        return roadRepository.existsByTruckIdAndStatusNotIn(truck.getId(), List.of(RoadStatus.ARRIVED, RoadStatus.COMPLETED));
//        return !truck.getRoads().isEmpty() && truck.getRoads().stream().anyMatch(e -> e.getStatus() != RoadStatus.COMPLETED
//                || e.getStatus() != RoadStatus.ARRIVED );
    }
}
