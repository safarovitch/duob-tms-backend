package tj.abad.duobtms.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import tj.abad.duobtms.database.model.CargoType;
import tj.abad.duobtms.database.model.CargoType_;
import tj.abad.duobtms.database.repository.CargoTypeRepository;
import tj.abad.duobtms.dto.CargoTypeDto;
import tj.abad.duobtms.exception.ConflictToDeleteException;
import tj.abad.duobtms.exception.DuplicateException;
import tj.abad.duobtms.mapper.CargoTypeMapper;
import tj.abad.duobtms.request.GetAllRequestParams;
import tj.abad.duobtms.service.CargoTypeService;

import java.util.List;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@Service
public class CargoTypeServiceImpl implements CargoTypeService {
    private final CargoTypeRepository cargoTypeRepository;
    private final CargoTypeMapper cargoTypeMapper;

    @Override
    public CargoTypeDto save(CargoTypeDto dto) throws DuplicateException {
        var cargoType = cargoTypeMapper.cargoTypeDtoToCargoType(dto);
        try {
            return cargoTypeMapper.cargoTypeToCargoTypeDto(cargoTypeRepository.save(cargoType));
        } catch (DataIntegrityViolationException e) {
            throw new DuplicateException(null, null, dto.getName());
        }
    }

    @Override
    public CargoTypeDto update(CargoTypeDto dto) throws DuplicateException {
        var cargoType = cargoTypeMapper.cargoTypeDtoToCargoType(dto);
        try {
            return cargoTypeMapper.cargoTypeToCargoTypeDto(cargoTypeRepository.save(cargoType));
        } catch (DataIntegrityViolationException e) {
            throw new DuplicateException(null, null, dto.getName());
        }
    }

    @Override
    public void delete(Long cargoTypeId) throws ConflictToDeleteException {
        var cargoType = cargoTypeRepository.getById(cargoTypeId);
        if (!cargoType.getTariffs().isEmpty()) throw new ConflictToDeleteException("Вид груза", cargoType.getName());
        cargoTypeRepository.deleteById(cargoTypeId);
    }

    @Override
    public Page<CargoTypeDto> getAll(GetAllRequestParams requestParams) {
        var customCode = cargoTypeRepository.findAll((Specification<CargoType>)
                (root, cq, cb) -> cb.like(cb.upper(root.get(CargoType_.NAME)), "%" + requestParams.getSearch().toUpperCase() + "%"), requestParams.page());
        return customCode.map(cargoTypeMapper::cargoTypeToCargoTypeDto);
    }

    @Override
    public List<CargoTypeDto> getAll() {
        return cargoTypeRepository.findAll().stream().map(cargoTypeMapper::cargoTypeToCargoTypeDto).collect(Collectors.toList());
    }
}
