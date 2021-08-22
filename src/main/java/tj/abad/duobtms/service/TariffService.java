package tj.abad.duobtms.service;

import org.springframework.data.domain.Page;
import tj.abad.duobtms.dto.TariffDto;
import tj.abad.duobtms.request.GetAllRequestParams;

public interface TariffService {
    TariffDto save(TariffDto dto);

    TariffDto update(TariffDto dto);

    void delete(Long tariffId);

    Page<TariffDto> getAll(GetAllRequestParams requestParams);

}
