package tj.abad.duobtms.service;

import org.springframework.data.domain.Page;
import tj.abad.duobtms.dto.CustomCodeDto;
import tj.abad.duobtms.request.GetAllRequestParams;

public interface CustomCodeService {
    CustomCodeDto save(CustomCodeDto dto);

    CustomCodeDto update(CustomCodeDto dto);

    void delete(Long customCodeId);

    Page<CustomCodeDto> getAll(GetAllRequestParams requestParams);
}
