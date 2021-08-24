package tj.abad.duobtms.service;

import org.springframework.data.domain.Page;
import tj.abad.duobtms.dto.ProviderDto;
import tj.abad.duobtms.exception.DuplicateException;
import tj.abad.duobtms.request.GetAllRequestParams;

import java.util.List;
import java.util.Optional;

public interface ProviderService {

    ProviderDto create(ProviderDto providerDto) throws DuplicateException;

    Optional<ProviderDto> update(Long id, ProviderDto providerDto) throws DuplicateException;

    void delete(Long id);

    Optional<ProviderDto> getById(Long id);

    Page<ProviderDto> getAll(GetAllRequestParams requestParams);
}
