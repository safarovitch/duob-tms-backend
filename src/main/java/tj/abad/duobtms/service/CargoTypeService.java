package tj.abad.duobtms.service;

import org.springframework.dao.DuplicateKeyException;
import org.springframework.data.domain.Page;
import tj.abad.duobtms.database.projection.CargoTypeOptionProjection;
import tj.abad.duobtms.dto.CargoTypeDto;
import tj.abad.duobtms.exception.ConflictToDeleteException;
import tj.abad.duobtms.request.GetAllRequestParams;
import tj.abad.duobtms.sync.projection.CargoTypeProjection;

import java.util.List;

public interface CargoTypeService {
    CargoTypeDto save(CargoTypeDto dto) throws DuplicateKeyException;

    CargoTypeDto update(CargoTypeDto dto) throws DuplicateKeyException;

    boolean setDefault(Long cargoTypeId);

    void delete(Long cargoTypeId) throws ConflictToDeleteException;

    Page<CargoTypeDto> getAll(GetAllRequestParams requestParams);

    List<CargoTypeOptionProjection> getAllForOption();

    List<CargoTypeDto> getAll();
}
