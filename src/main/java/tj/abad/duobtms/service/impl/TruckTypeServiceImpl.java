package tj.abad.duobtms.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tj.abad.duobtms.database.model.TruckType;
import tj.abad.duobtms.database.repository.TruckTypeRepository;
import tj.abad.duobtms.service.TruckTypeService;

import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
@Service
public class TruckTypeServiceImpl implements TruckTypeService {

    private final TruckTypeRepository truckTypeRepository;

    @Override
    public TruckType create(TruckType truckType) {
        return truckTypeRepository.save(truckType);
    }

    @Override
    public Optional<TruckType> update(Long id, TruckType truckType) {
        var type = truckTypeRepository.getById(id);
        type.setName(truckType.getName());
        return Optional.of(truckTypeRepository.save(type));
    }

    @Override
    public void delete(Long id) {
        truckTypeRepository.deleteById(id);
    }

    @Override
    public Optional<TruckType> getById(Long id) {
        return Optional.of(truckTypeRepository.getById(id));
    }

    @Override
    public List<TruckType> getAll() {
        return truckTypeRepository.findAll();
    }
}
