package tj.abad.duobtms.service;

import org.springframework.data.domain.Page;
import tj.abad.duobtms.database.model.RefuelingType;
import tj.abad.duobtms.dto.FuelDto;
import tj.abad.duobtms.request.GetAllRequestParams;

import java.util.List;

public interface FuelService {
    FuelDto save(FuelDto dto);

    FuelDto update(FuelDto dto);

    void delete(Long fuelId);

    Page<FuelDto> getAll(GetAllRequestParams requestParams);

    List<FuelDto> getAll(Long roadId, RefuelingType type);
}
