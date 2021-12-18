package tj.abad.duobtms.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tj.abad.duobtms.database.model.Tariff;
import tj.abad.duobtms.database.repository.CargoTypeRepository;
import tj.abad.duobtms.database.repository.TariffRepository;
import tj.abad.duobtms.database.repository.WarehouseRepository;
import tj.abad.duobtms.database.specification.TariffSpecification;
import tj.abad.duobtms.dto.TariffDto;
import tj.abad.duobtms.mapper.TariffMapper;
import tj.abad.duobtms.request.GetAllRequestParams;
import tj.abad.duobtms.service.TariffService;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Transactional
@Service
@RequiredArgsConstructor
public class TariffServiceImpl implements TariffService {
    private final TariffRepository tariffRepository;
    private final TariffMapper tariffMapper;
    private final WarehouseRepository warehouseRepository;

    @Override
    public TariffDto save(TariffDto dto) throws DuplicateKeyException {
        var tariff = tariffMapper.toEntity(dto);
        tariff.setWarehouse(warehouseRepository.getById(dto.getWarehouseId()));
        try {
            return tariffMapper.toDto(tariffRepository.save(tariff));
        } catch (DataIntegrityViolationException e) {
            throw new DuplicateKeyException(dto.getName());
        }
    }

    @Override
    public TariffDto update(TariffDto dto) throws DuplicateKeyException {
        var tariff = tariffMapper.toEntity(dto);
        tariff.setWarehouse(warehouseRepository.getById(dto.getWarehouseId()));
        try {
            return tariffMapper.toDto(tariffRepository.save(tariff));
        } catch (DataIntegrityViolationException e) {
            throw new DuplicateKeyException(dto.getName());
        }
    }

    @Override
    public boolean setDefault(Long tariffId) {
        var tariff = tariffRepository.getById(tariffId);

        var warehouse = tariff.getWarehouse();
        var tariffTrue = tariffRepository.getByDefaultValueIsTrueAndWarehouseIs(warehouse);
        if (tariffTrue != null) {
            tariffTrue.setDefaultValue(false);
            tariffRepository.save(tariffTrue);
        }

        tariff.setDefaultValue(true);
        tariffRepository.save(tariff);

        return true;
    }

    @Override
    public void delete(Long tariffId) {
        tariffRepository.deleteById(tariffId);
    }

    @Override
    public Page<TariffDto> getAll(GetAllRequestParams requestParams) {

        Sort.TypedSort<Tariff> tariffTypedSort = Sort.sort(Tariff.class);
        var customSort = tariffTypedSort.by((Tariff tariff1) -> tariff1.getName()).ascending()
                .and(tariffTypedSort.by((Tariff tariff2) -> tariff2.getWarehouse().getName()).ascending());

        var tariff = tariffRepository.findAll(TariffSpecification.getSpecification(requestParams),
                PageRequest.of(requestParams.getPage() - 1, requestParams.getSize(), customSort));

        return tariff.map(tariffMapper::toDto);
    }
}
