package tj.abad.duobtms.service;

import tj.abad.duobtms.database.model.Provider;
import tj.abad.duobtms.dto.ProviderDto;

import java.util.List;
import java.util.Optional;

public interface ProviderService {

    ProviderDto create(ProviderDto providerDto);

    Optional<ProviderDto> update(Long id, ProviderDto providerDto);

    void delete(Long id);

    Optional<ProviderDto> getById(Long id);

    List<Provider> getAll();
}
