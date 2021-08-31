package tj.abad.duobtms.service;

import org.springframework.data.domain.Page;
import tj.abad.duobtms.dto.CargoTypeDto;
import tj.abad.duobtms.exception.ConflictToDeleteException;
import tj.abad.duobtms.exception.DuplicateException;
import tj.abad.duobtms.request.GetAllRequestParams;

import java.util.List;

public interface CargoTypeService {
    CargoTypeDto save(CargoTypeDto dto) throws DuplicateException;

    CargoTypeDto update(CargoTypeDto dto) throws DuplicateException;

    void delete(Long cargoTypeId) throws ConflictToDeleteException;

    Page<CargoTypeDto> getAll(GetAllRequestParams requestParams);

    List<CargoTypeDto> getAll();
}
