package tj.abad.duobtms.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import tj.abad.duobtms.database.repository.CargoTypeRepository;
import tj.abad.duobtms.database.repository.TariffRepository;
import tj.abad.duobtms.database.repository.WarehouseRepository;
import tj.abad.duobtms.database.specification.TariffSpecification;
import tj.abad.duobtms.dto.TariffDto;
import tj.abad.duobtms.mapper.TariffMapper;
import tj.abad.duobtms.request.GetAllRequestParams;
import tj.abad.duobtms.service.TariffService;

@Service
@RequiredArgsConstructor
public class TariffServiceImpl implements TariffService {
    private final TariffRepository tariffRepository;
    private final TariffMapper tariffMapper;
    private final WarehouseRepository warehouseRepository;
    private final CargoTypeRepository cargoTypeRepository;

    @Override
    public TariffDto save(TariffDto dto) throws DuplicateKeyException {
        var tariff = tariffMapper.toEntity(dto);
        tariff.setWarehouse(warehouseRepository.getById(dto.getWarehouseId()));
        tariff.setCargoType(cargoTypeRepository.getById(dto.getCargoTypeId()));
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
        tariff.setCargoType(cargoTypeRepository.getById(dto.getCargoTypeId()));
        try {
            return tariffMapper.toDto(tariffRepository.save(tariff));
        } catch (DataIntegrityViolationException e) {
            throw new DuplicateKeyException(dto.getName());
        }
    }

    @Override
    public void delete(Long tariffId) {
        tariffRepository.deleteById(tariffId);
    }

    @Override
    public Page<TariffDto> getAll(GetAllRequestParams requestParams) {
        return tariffRepository.findAll(TariffSpecification.getSpecification(requestParams), requestParams.page()).map(tariffMapper::toDto);
    }
}
