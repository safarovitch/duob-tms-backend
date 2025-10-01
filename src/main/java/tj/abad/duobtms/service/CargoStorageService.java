package tj.abad.duobtms.service;

import org.springframework.data.domain.Page;
import tj.abad.duobtms.dto.CargoStorageDto;
import tj.abad.duobtms.request.GetAllRequestParams;

public interface CargoStorageService {

    CargoStorageDto create(CargoStorageDto cargoStorageDto);

    Page<CargoStorageDto> getAll(GetAllRequestParams requestParams);
    
}
