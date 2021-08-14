package tj.abad.duobtms.service;

import tj.abad.duobtms.database.model.Provider;
import tj.abad.duobtms.dto.ProviderDto;

import java.util.List;

public interface ProviderService {

    ProviderDto create(ProviderDto providerDto);

    ProviderDto update(ProviderDto providerDto);

    void delete(Long id);

    ProviderDto getById(Long id, boolean isDeleted);

    List<Provider> getAll();
}
