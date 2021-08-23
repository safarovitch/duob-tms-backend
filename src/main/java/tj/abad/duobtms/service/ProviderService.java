package tj.abad.duobtms.service;

import org.springframework.data.domain.Page;
import tj.abad.duobtms.dto.ProviderDto;
import tj.abad.duobtms.request.GetAllRequestParams;

import java.util.List;
import java.util.Optional;

public interface ProviderService {

    ProviderDto create(ProviderDto providerDto);

    Optional<ProviderDto> update(Long id, ProviderDto providerDto);

    void delete(Long id);

    Optional<ProviderDto> getById(Long id);

    Page<ProviderDto> getAll(GetAllRequestParams requestParams);
}
