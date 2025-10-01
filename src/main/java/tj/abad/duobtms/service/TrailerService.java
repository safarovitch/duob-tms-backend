package tj.abad.duobtms.service;

import org.springframework.dao.DuplicateKeyException;
import org.springframework.data.domain.Page;
import tj.abad.duobtms.database.model.Trailer;
import tj.abad.duobtms.database.projection.TrailerOptionProjection;
import tj.abad.duobtms.request.GetAllRequestParams;

import java.util.List;
import java.util.Optional;

public interface TrailerService {

    Trailer create(Trailer trailer) throws DuplicateKeyException;

    Optional<Trailer> update(Long id, Trailer trailerDto) throws DuplicateKeyException;

    Optional<Trailer> getById(Long id);

    void delete(Long id);

    Page<Trailer> getAll(GetAllRequestParams requestParams);

    List<TrailerOptionProjection> getAll();

}
