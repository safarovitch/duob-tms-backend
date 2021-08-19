package tj.abad.duobtms.service;

import org.springframework.data.domain.Page;
import tj.abad.duobtms.dto.CargoTypeDto;
import tj.abad.duobtms.request.GetAllRequestParams;

public interface CargoTypeService {
    CargoTypeDto save(CargoTypeDto dto);

    CargoTypeDto update(CargoTypeDto dto);

    void delete(Long cargoTypeId);

    Page<CargoTypeDto> getAll(GetAllRequestParams requestParams);
}
