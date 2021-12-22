package tj.abad.duobtms.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tj.abad.duobtms.database.model.CargoType;
import tj.abad.duobtms.database.model.CargoType_;
import tj.abad.duobtms.database.model.Product;
import tj.abad.duobtms.database.repository.CargoTypeRepository;
import tj.abad.duobtms.dto.CargoTypeDto;
import tj.abad.duobtms.exception.ConflictToDeleteException;
import tj.abad.duobtms.mapper.CargoTypeMapper;
import tj.abad.duobtms.request.GetAllRequestParams;
import tj.abad.duobtms.service.CargoTypeService;

import java.util.List;
import java.util.stream.Collectors;

@Transactional
@RequiredArgsConstructor
@Service
public class CargoTypeServiceImpl implements CargoTypeService {
    private final CargoTypeRepository repository;
    private final CargoTypeMapper mapper;

    @Override
    public CargoTypeDto save(CargoTypeDto dto) throws DuplicateKeyException {
        var cargoType = mapper.cargoTypeDtoToCargoType(dto);
        try {
            return mapper.cargoTypeToCargoTypeDto(repository.save(cargoType));
        } catch (DataIntegrityViolationException e) {
            throw new DuplicateKeyException(dto.getName());
        }
    }

    @Override
    public CargoTypeDto update(CargoTypeDto dto) throws DuplicateKeyException {
        var cargoType = mapper.cargoTypeDtoToCargoType(dto);
        try {
            return mapper.cargoTypeToCargoTypeDto(repository.save(cargoType));
        } catch (DataIntegrityViolationException e) {
            throw new DuplicateKeyException(dto.getName());
        }
    }

    @Override
    public boolean setDefault(Long cargoTypeId) {
        var cargoType = repository.getByDefaultValueIsTrue();
        if (cargoType != null) {
            cargoType.setDefaultValue(false);
            repository.save(cargoType);
        }
        var cargoTypeTrue = repository.getById(cargoTypeId);
        cargoTypeTrue.setDefaultValue(true);
        repository.save(cargoTypeTrue);
        return true;
    }

    @Override
    public void delete(Long cargoTypeId) throws ConflictToDeleteException {
        repository.deleteById(cargoTypeId);
    }

    @Override
    public Page<CargoTypeDto> getAll(GetAllRequestParams requestParams) {

        Sort.TypedSort<CargoType> cargoTypeTypedSort = Sort.sort(CargoType.class);

        var customSort = cargoTypeTypedSort.by(CargoType::getDefaultValue).descending();

        var cargoTypes = repository.findAll((Specification<CargoType>)
                (root, cq, cb) -> cb.like(cb.upper(root.get(CargoType_.NAME)), "%" + requestParams.getSearch().toUpperCase() + "%"), PageRequest.of(requestParams.getPage() - 1, requestParams.getSize(), customSort));
        return cargoTypes.map(mapper::cargoTypeToCargoTypeDto);
    }

    @Override
    public List<CargoTypeDto> getAll() {
        return repository.findAll().stream().map(mapper::cargoTypeToCargoTypeDto).collect(Collectors.toList());
    }
}
