package tj.abad.duobtms.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import tj.abad.duobtms.database.model.Trailer;
import tj.abad.duobtms.database.projection.TrailerOptionProjection;
import tj.abad.duobtms.database.repository.TrailerRepository;
import tj.abad.duobtms.mapper.TruckMapper;
import tj.abad.duobtms.request.GetAllRequestParams;
import tj.abad.duobtms.service.TrailerService;

import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
@Service
public class TrailerServiceImpl implements TrailerService {
    private final TrailerRepository repository;
    private final TruckMapper truckMapper;

    @Override
    public Trailer create(Trailer trailer) throws DuplicateKeyException {
        try {
            return repository.save(trailer);
        } catch (DataIntegrityViolationException e) {
            throw new DuplicateKeyException(trailer.getNumber());
        }
    }

    @Override
    public Optional<Trailer> update(Long id, Trailer newTrailer) throws DuplicateKeyException {
        try {
            return repository.findById(id).map(trailer -> repository.save(
                    truckMapper.applyTrailer(newTrailer, trailer)));
        } catch (DataIntegrityViolationException e) {
            throw new DuplicateKeyException(newTrailer.getNumber());
        }
    }

    @Override
    public Optional<Trailer> getById(Long id) {
        return repository.findById(id);
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }

    @Override
    public Page<Trailer> getAll(GetAllRequestParams requestParams) {
        return repository.findAll(requestParams.page());
    }

    @Override
    public List<TrailerOptionProjection> getAll() {
        return repository.findAllProjectedBy(TrailerOptionProjection.class);
    }
}
