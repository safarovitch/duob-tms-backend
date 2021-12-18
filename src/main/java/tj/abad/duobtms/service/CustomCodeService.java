package tj.abad.duobtms.service;

import org.springframework.dao.DuplicateKeyException;
import org.springframework.data.domain.Page;
import tj.abad.duobtms.dto.CustomCodeDto;
import tj.abad.duobtms.exception.ConflictToDeleteException;
import tj.abad.duobtms.request.GetAllRequestParams;

public interface CustomCodeService {
    CustomCodeDto save(CustomCodeDto dto) throws DuplicateKeyException;

    CustomCodeDto update(CustomCodeDto dto) throws DuplicateKeyException;

    boolean setDefault(Long customCodeId);

    void delete(Long customCodeId) throws ConflictToDeleteException;

    Page<CustomCodeDto> getAll(GetAllRequestParams requestParams);
}
