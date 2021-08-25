package tj.abad.duobtms.service;

import org.springframework.data.domain.Page;
import tj.abad.duobtms.dto.TariffDto;
import tj.abad.duobtms.exception.DuplicateException;
import tj.abad.duobtms.request.GetAllRequestParams;

public interface TariffService {
    TariffDto save(TariffDto dto) throws DuplicateException;

    TariffDto update(TariffDto dto) throws DuplicateException;

    void delete(Long tariffId);

    Page<TariffDto> getAll(GetAllRequestParams requestParams);

}
