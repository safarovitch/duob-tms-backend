package tj.abad.duobtms.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tj.abad.duobtms.database.model.IncomeCargo;
import tj.abad.duobtms.database.model.Tariff;
import tj.abad.duobtms.database.projection.TariffOptionProjection;
import tj.abad.duobtms.database.repository.IncomeCargoRepository;
import tj.abad.duobtms.database.repository.TariffRepository;
import tj.abad.duobtms.database.repository.WarehouseRepository;
import tj.abad.duobtms.database.specification.TariffSpecification;
import tj.abad.duobtms.dto.TariffDto;
import tj.abad.duobtms.mapper.TariffMapper;
import tj.abad.duobtms.request.GetAllRequestParams;
import tj.abad.duobtms.service.TariffService;
import tj.abad.duobtms.utils.CargoCalculations;
import tj.abad.duobtms.utils.SessionUtils;

import java.math.BigInteger;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Transactional
@Service
@RequiredArgsConstructor
public class TariffServiceImpl implements TariffService {
    private final TariffRepository repository;
    private final TariffMapper mapper;
    private final WarehouseRepository warehouseRepository;
    private final CargoCalculations calculation;
    private final IncomeCargoRepository incomeCargoRepository;

    @Override
    public TariffDto save(TariffDto dto) throws DuplicateKeyException {
        if (!repository.existsByName(dto.getName())) {
            var tariff = mapper.toEntity(dto);
            tariff.setWarehouse(warehouseRepository.getById(dto.getWarehouseId()));
            try {
                return mapper.toDto(repository.save(tariff));
            } catch (DataIntegrityViolationException e) {
                throw new DuplicateKeyException(dto.getName());
            }
        } else {
            throw new DuplicateKeyException(dto.getName());
        }
    }

    @Override
    public TariffDto update(TariffDto dto) throws DuplicateKeyException {
        var employee = SessionUtils.currentEmployee();
        var oldTariff = repository.getById(dto.getId());
        var warehouse = warehouseRepository.getById(dto.getWarehouseId());
        if (dto.getCreatedDate() != null
                && (dto.getCreatedDate().isBefore(oldTariff.getCreatedDate().toLocalDate())
                || dto.getCreatedDate().isEqual(oldTariff.getCreatedDate().toLocalDate()))) {
            var updatedTariff = mapper.apply(dto, oldTariff);
            updatedTariff.setCreatedDate(dto.getCreatedDate().atStartOfDay());
            updatedTariff.setWarehouse(warehouse);
            updatedTariff.setUpdatedBy(employee);
            var result = repository.save(updatedTariff);
            recalculation(result);
            return mapper.toDto(result);
        }

        var newTariff = mapper.toEntity(dto);
        newTariff.setId(null);
        newTariff.setWarehouse(warehouse);

        try {
            var tariff = repository.save(newTariff);
            oldTariff.setParent(tariff);
            oldTariff.setUpdatedBy(employee);
            repository.save(oldTariff);
            return mapper.toDto(tariff);
        } catch (DataIntegrityViolationException e) {
            throw new DuplicateKeyException(dto.getName());
        }
    }

    @Override
    public boolean setDefault(Long tariffId) {
        var tariff = repository.getById(tariffId);

        var warehouse = tariff.getWarehouse();
        var tariffTrue = repository.getByDefaultValueIsTrueAndWarehouseIs(warehouse);
        if (tariffTrue != null) {
            tariffTrue.setDefaultValue(false);
            repository.save(tariffTrue);
        }

        tariff.setDefaultValue(true);
        repository.save(tariff);

        return true;
    }

    @Override
    public void delete(Long tariffId) {
        if (incomeCargoRepository.existsByTariffId(tariffId)) {
            throw new IllegalArgumentException("Тариф с такой идентификатор имеет грузы");
        } else {
            var tariff = repository.getById(tariffId);
            var tariffChild = repository.getByParent(tariff);
            if (tariffChild != null) {
                tariffChild.setParent(null);
                repository.save(tariffChild);
            }
            repository.deleteById(tariffId);
        }
    }

    @Override
    public Page<TariffDto> getAll(GetAllRequestParams requestParams) {

        Sort.TypedSort<Tariff> tariffTypedSort = Sort.sort(Tariff.class);
        var customSort = tariffTypedSort.by(Tariff::getDefaultValue).descending()
                .and(tariffTypedSort.by((Tariff tariff2) -> tariff2.getWarehouse().getName()).ascending());

        var tariff = repository.findAll(TariffSpecification.getSpecification(requestParams),
                PageRequest.of(requestParams.getPage() - 1, requestParams.getSize(), customSort));

        return tariff.map(mapper::toDto);
    }

    @Override
    public List<TariffDto> getTariffHistoryById(Long tariffId) {
        var tariff = repository.getById(tariffId);
        ArrayList<TariffDto> list = new ArrayList<>();
        list.add(mapper.toDto(tariff));
        var child = repository.getByParent(tariff);
        while (child != null) {
            list.add(mapper.toDto(child));
            child = repository.getByParent(child);
        }
        return list;
    }

    @Override
    public List<TariffOptionProjection> getAllForOption(Long tariffId) {
        var tuple = repository.getByIdWithWarehouseId(tariffId);
        return repository.findAllByWarehouseId(((BigInteger) tuple.get("warehouseId")).longValue());
    }

    public LocalDate getPrevDate(Long tariffId) {
        var tariff = repository.getById(tariffId);
        var prefDate = repository.fetchPrevDateByParentId(tariff);
        return prefDate != null ? ((LocalDateTime) prefDate).toLocalDate() : tariff.getCreatedDate().minusMonths(2).toLocalDate();
    }

    private void recalculation(Tariff tariff) {
        var cargosOfTariff = incomeCargoRepository.findAllByTariffId(tariff.getId());
        cargosOfTariff.forEach(calculation::cargoCalculations);
        incomeCargoRepository.saveAll(cargosOfTariff);
        var childTariff = repository.getByParent(tariff);
        if (childTariff != null) {
            List<IncomeCargo> cargosOfChildTariff = incomeCargoRepository.
                    findAllByTariffIdAndCreatedDateGreaterThanEqual(childTariff.getId(), tariff.getCreatedDate());
            if (!cargosOfChildTariff.isEmpty()) {
                cargosOfChildTariff.forEach(e -> {
                    calculation.cargoCalculations(e);
                    e.setTariff(tariff);
                });
                incomeCargoRepository.saveAll(cargosOfChildTariff);
            }
        }
    }
}
