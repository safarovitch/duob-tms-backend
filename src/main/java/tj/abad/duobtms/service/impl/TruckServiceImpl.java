package tj.abad.duobtms.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import tj.abad.duobtms.database.repository.TruckRepository;
import tj.abad.duobtms.database.specification.TruckSpecification;
import tj.abad.duobtms.dto.TruckDto;
import tj.abad.duobtms.dto.TruckGetDto;
import tj.abad.duobtms.exception.DuplicateException;
import tj.abad.duobtms.mapper.TruckMapper;
import tj.abad.duobtms.request.GetAllRequestParams;
import tj.abad.duobtms.service.TruckService;

import java.util.Optional;


@RequiredArgsConstructor
@Service
public class TruckServiceImpl implements TruckService {

    private final TruckRepository truckRepository;
    private final TruckMapper truckMapper;

    @Override
    public TruckDto create(TruckDto truckDto) throws DuplicateException {
        var truck = truckMapper.truckDtoToTruck(truckDto);

        try {
            truckRepository.save(truck);
            return truckMapper.truckToTruckDto(truck);
        } catch (DataIntegrityViolationException e) {
            throw new DuplicateException(null, truckDto.getTruckNumber(), null);
        }
    }

    @Override
    public Optional<TruckDto> update(Long id, TruckDto truckDto) throws DuplicateException {
        try {
            return truckRepository.findById(id).map(truck -> {
                truck.apply(truckDto);
                return truckMapper.truckToTruckDto(truckRepository.save(truck));
            });
        } catch (DataIntegrityViolationException e) {
            throw new DuplicateException(null, truckDto.getTruckNumber(), null);
        }
    }

    @Override
    public Optional<TruckGetDto> getById(Long id){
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
}
