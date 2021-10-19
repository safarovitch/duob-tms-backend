package tj.abad.duobtms.service;

import org.springframework.data.domain.Page;
import tj.abad.duobtms.database.model.Trailer;
import tj.abad.duobtms.database.projection.TrailerOptionProjection;
import tj.abad.duobtms.dto.TrailerDto;
import tj.abad.duobtms.exception.DuplicateException;
import tj.abad.duobtms.request.GetAllRequestParams;

import java.util.List;
import java.util.Optional;

public interface TrailerService {

    Trailer create(Trailer trailer) throws DuplicateException;

    Optional<Trailer> update(Long id, Trailer trailerDto) throws DuplicateException;

    Optional<Trailer> getById(Long id);

    void delete(Long id);

    Page<Trailer> getAll(GetAllRequestParams requestParams);

    List<TrailerOptionProjection> getAll();

}
