package tj.abad.duobtms.service;

import org.springframework.data.domain.Page;
import tj.abad.duobtms.dto.CustomCodeDto;
import tj.abad.duobtms.exception.ConflictToDeleteException;
import tj.abad.duobtms.exception.DuplicateException;
import tj.abad.duobtms.request.GetAllRequestParams;

public interface CustomCodeService {
    CustomCodeDto save(CustomCodeDto dto) throws DuplicateException;

    CustomCodeDto update(CustomCodeDto dto) throws DuplicateException;

    void delete(Long customCodeId) throws ConflictToDeleteException;

    Page<CustomCodeDto> getAll(GetAllRequestParams requestParams);
}
