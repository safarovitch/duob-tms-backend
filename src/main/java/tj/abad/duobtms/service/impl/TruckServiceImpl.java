package tj.abad.duobtms.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import tj.abad.duobtms.database.repository.TruckRepository;
import tj.abad.duobtms.database.repository.TruckTypeRepository;
import tj.abad.duobtms.database.specification.TruckSpecification;
import tj.abad.duobtms.dto.TruckDto;
import tj.abad.duobtms.dto.TruckGetDto;
import tj.abad.duobtms.exception.DuplicateException;
import tj.abad.duobtms.mapper.TruckMapper;
import tj.abad.duobtms.request.GetAllRequestParams;
import tj.abad.duobtms.service.TruckService;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;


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
    public Optional<TruckGetDto> getById(Long id) {
        return truckRepository.findById(id).map(truckMapper::truckToTruckGetDto);
    }

    @Override
    public void delete(Long id) {
        truckRepository.deleteById(id);
    }

    @Override
    public Page<TruckGetDto> getAll(GetAllRequestParams requestParams) {
        var trucks = truckRepository.findAll(TruckSpecification.getSpecification(requestParams), requestParams.page());
        return trucks.map(truckMapper::truckToTruckGetDto);
    }

    @Override
    public List<TruckGetDto> getAll() {
        var trucks = truckRepository.findAll()
                .stream()
                .map(truck -> truckMapper.truckToTruckGetDto(truck))
                .collect(Collectors.toList());
        return trucks;
    }
}
