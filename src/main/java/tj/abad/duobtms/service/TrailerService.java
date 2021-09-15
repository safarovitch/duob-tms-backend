package tj.abad.duobtms.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import tj.abad.duobtms.dto.TrailerDto;
import tj.abad.duobtms.exception.DuplicateException;
import tj.abad.duobtms.request.GetAllRequestParams;

import java.util.Optional;

public interface TrailerService {

    TrailerDto create(TrailerDto trailerDto) throws DuplicateException;

    Optional<TrailerDto> update(Long id, TrailerDto trailerDto) throws DuplicateException;

    Optional<TrailerDto> getById(Long id);

    void delete(Long id);

    Page<TrailerDto> getAll(GetAllRequestParams requestParams);

}
