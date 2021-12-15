package tj.abad.duobtms.service;

import org.springframework.dao.DuplicateKeyException;
import org.springframework.data.domain.Page;
import tj.abad.duobtms.dto.TariffDto;
import tj.abad.duobtms.request.GetAllRequestParams;

public interface TariffService {
    TariffDto save(TariffDto dto) throws DuplicateKeyException;

    TariffDto update(TariffDto dto) throws DuplicateKeyException;

    boolean setDefault(Long tariffId);

    void delete(Long tariffId);

    Page<TariffDto> getAll(GetAllRequestParams requestParams);

}
