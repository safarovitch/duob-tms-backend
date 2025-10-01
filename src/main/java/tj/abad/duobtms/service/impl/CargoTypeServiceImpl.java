package tj.abad.duobtms.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tj.abad.duobtms.database.model.CargoType;
import tj.abad.duobtms.database.model.CargoType_;
import tj.abad.duobtms.database.projection.CargoTypeOptionProjection;
import tj.abad.duobtms.database.repository.CargoTypeRepository;
import tj.abad.duobtms.dto.CargoTypeDto;
import tj.abad.duobtms.exception.ConflictToDeleteException;
import tj.abad.duobtms.mapper.CargoTypeMapper;
import tj.abad.duobtms.request.GetAllRequestParams;
import tj.abad.duobtms.service.CargoTypeService;
import tj.abad.duobtms.sync.projection.CargoTypeProjection;

import javax.persistence.EntityNotFoundException;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@Transactional
@Service
public class CargoTypeServiceImpl implements CargoTypeService {
    private final CargoTypeRepository repository;
    private final CargoTypeMapper mapper;

    @Override
    public CargoTypeDto save(CargoTypeDto dto) throws DuplicateKeyException {
        var exist = repository.findFirstByName(dto.getName());
        if (exist == null) {
            var ct = mapper.toEntity(dto);
            return mapper.toDto(repository.save(ct));
        } else {
            throw new DuplicateKeyException(dto.getName());
        }
    }

    @Override
    public CargoTypeDto update(CargoTypeDto dto) throws DuplicateKeyException {
        var oldCT = repository.findById(dto.getId())
                .orElseThrow(() -> new EntityNotFoundException("Вид груза с таким идентификатором  " + dto.getId() + " не существует"));
        var exist = repository.findFirstByName(dto.getName());
        if (exist == null || Objects.equals(oldCT.getId(), exist.getId())) {
            var updated = mapper.apply(dto, oldCT);
            return mapper.toDto(repository.save(updated));
        } else {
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
        return cargoTypes.map(mapper::toDto);
    }

    @Override
    public List<CargoTypeDto> getAll() {
        return repository.findAll().stream().map(mapper::toDto).collect(Collectors.toList());
    }

    @Override
    public List<CargoTypeOptionProjection> getAllForOption() {
        return repository.findAllProjectedBy(CargoTypeOptionProjection.class);
    }
}
