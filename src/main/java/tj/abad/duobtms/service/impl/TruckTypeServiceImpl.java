package tj.abad.duobtms.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import tj.abad.duobtms.database.model.TruckType;
import tj.abad.duobtms.database.projection.TruckTypeProjection;
import tj.abad.duobtms.database.repository.TruckTypeRepository;
import tj.abad.duobtms.exception.ConflictToDeleteException;
import tj.abad.duobtms.request.GetAllRequestParams;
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
        return truckTypeRepository.findById(id).map(tt -> {
            tt.apply(truckType);
            return truckTypeRepository.save(tt);
        });
    }

    @Override
    public void delete(Long id) throws ConflictToDeleteException {
        var type = truckTypeRepository.getById(id);
        if (!type.getTrucks().isEmpty())
            throw new ConflictToDeleteException(type.getName() + "  используется в машинах!");
        truckTypeRepository.deleteById(id);
    }

    @Override
    public Optional<TruckType> getById(Long id) {
        return truckTypeRepository.findById(id);
    }

    @Override
    public Page<TruckType> getAll(GetAllRequestParams requestParams) {
        return truckTypeRepository.findAll(requestParams.page());
    }

    @Override
    public List<TruckTypeProjection> getAll() {
        return truckTypeRepository.getAll();
    }
}
