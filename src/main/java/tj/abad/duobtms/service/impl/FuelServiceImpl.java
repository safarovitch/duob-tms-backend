package tj.abad.duobtms.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import tj.abad.duobtms.database.model.RefuelingType;
import tj.abad.duobtms.database.repository.FuelRepository;
import tj.abad.duobtms.database.repository.RoadRepository;
import tj.abad.duobtms.dto.FuelDto;
import tj.abad.duobtms.mapper.FuelMapper;
import tj.abad.duobtms.request.GetAllRequestParams;
import tj.abad.duobtms.request.RequestOutcomeFuel;
import tj.abad.duobtms.service.FuelService;
import tj.abad.duobtms.service.FuelTransactionService;
import tj.abad.duobtms.utils.SessionUtils;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class FuelServiceImpl implements FuelService {
    private final FuelMapper fuelMapper;
    private final FuelRepository fuelRepository;
    private final FuelTransactionService fuelTransactionService;
    private final RoadRepository roadRepository;

    @Override
    public FuelDto save(FuelDto dto) {
        var road = roadRepository.getById(dto.getRoadId());
        if(dto.getType() == RefuelingType.ON_BASE) {
            var requestFuelOutcome = new RequestOutcomeFuel(road.getTruck().getId(), BigDecimal.valueOf(dto.getLiter()), dto.getDescription());
            fuelTransactionService.outcome(requestFuelOutcome, SessionUtils.currentUser());
        }
        return fuelMapper.fuelToFuelDto(fuelRepository.save(fuelMapper.fuelDtoToFuel(dto)));
    }

    @Override
    public FuelDto update(FuelDto dto) {
        return fuelMapper.fuelToFuelDto(fuelRepository.save(fuelMapper.apply(dto, fuelRepository.getById(dto.getId()))));
    }

    @Override
    public void delete(Long fuelId) {
        fuelRepository.deleteById(fuelId);
    }

    @Override
    public Page<FuelDto> getAll(GetAllRequestParams requestParams) {
        return null;
    }

    @Override
    public List<FuelDto> getAll(Long roadId, RefuelingType type) {
        return fuelRepository.getAllByRoadIdAndType(roadId, type).stream().map(fuelMapper::fuelToFuelDto).collect(Collectors.toList());
    }
}
