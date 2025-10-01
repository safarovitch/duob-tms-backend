package tj.abad.duobtms.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import tj.abad.duobtms.database.repository.CargoStorageRepository;
import tj.abad.duobtms.dto.CargoStorageDto;
import tj.abad.duobtms.mapper.CargoStorageMapper;
import tj.abad.duobtms.request.GetAllRequestParams;
import tj.abad.duobtms.service.CargoStorageService;

@RequiredArgsConstructor
@Service
public class CargoStorageServiceImpl implements CargoStorageService {
    private final CargoStorageRepository repository;
    private final CargoStorageMapper mapper;

    @Override
    public CargoStorageDto create(CargoStorageDto cargoStorageDto) {
        var cargoStorage = repository.save(mapper.storageDtoToStorage(cargoStorageDto));
        return mapper.storageToStorageDto(cargoStorage);
    }

    @Override
    public Page<CargoStorageDto> getAll(GetAllRequestParams requestParams) {
        var cargoStorages = repository.findAll(requestParams.page()).map(mapper::storageToStorageDto);
        return cargoStorages;
    }
}
