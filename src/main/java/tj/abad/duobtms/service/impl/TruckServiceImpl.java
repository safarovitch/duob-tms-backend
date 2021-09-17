package tj.abad.duobtms.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import tj.abad.duobtms.database.projectoin.TruckProjection;
import tj.abad.duobtms.database.repository.TruckRepository;
import tj.abad.duobtms.database.repository.TruckTypeRepository;
import tj.abad.duobtms.dto.TruckDto;
import tj.abad.duobtms.exception.ConflictToDeleteException;
import tj.abad.duobtms.exception.DuplicateException;
import tj.abad.duobtms.mapper.TruckMapper;
import tj.abad.duobtms.request.GetAllRequestParams;
import tj.abad.duobtms.service.TruckService;

import java.util.List;
import java.util.Optional;


@RequiredArgsConstructor
@Service
public class TruckServiceImpl implements TruckService {

    private final TruckRepository truckRepository;
    private final TruckMapper truckMapper;
    private final TruckTypeRepository truckTypeRepository;

    @Override
    public TruckDto create(TruckDto truckDto) throws DuplicateException {
        var truck = truckMapper.truckDtoToTruck(truckDto);
        var type = truckTypeRepository.getById(truckDto.getTypeId());
        truck.setType(type);
        try {
            truckRepository.save(truck);
            return truckMapper.truckToTruckDto(truck);
        } catch (DataIntegrityViolationException e) {
            throw new DuplicateException(null, truckDto.getNumber(), null);
        }
    }

    @Override
    public Optional<TruckDto> update(Long id, TruckDto truckDto) throws DuplicateException {
        var type = truckTypeRepository.getById(truckDto.getTypeId());
        try {
            return truckRepository.findById(id).map(truck -> {
                truck.apply(truckDto);
                truck.setType(type);
                return truckMapper.truckToTruckDto(truckRepository.save(truck));
            });
        } catch (DataIntegrityViolationException e) {
            throw new DuplicateException(null, truckDto.getNumber(), null);
        }
    }

    @Override
    public Optional<TruckDto> getById(Long id) {
        return truckRepository.findById(id).map(truckMapper::truckToTruckDto);
    }

    @Override
    public void delete(Long id) throws ConflictToDeleteException {
        var truck = truckRepository.getById(id);
        if (truck.getTrailer() != null) throw new ConflictToDeleteException("Машина", truck.getNumber());
        truckRepository.deleteById(id);
    }

    @Override
    public Page<TruckDto> getAll(GetAllRequestParams requestParams) {
        var trucks = truckRepository.findAll(requestParams.page());
        return trucks.map(truckMapper::truckToTruckDto);
    }

    @Override
    public List<TruckProjection> getAll() {
        return truckRepository.getAll();
    }
}
