package tj.abad.duobtms.service;

import org.springframework.dao.DuplicateKeyException;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.Query;
import tj.abad.duobtms.database.projection.TariffOptionProjection;
import tj.abad.duobtms.dto.TariffDto;
import tj.abad.duobtms.request.GetAllRequestParams;

import java.time.LocalDate;
import java.util.List;

public interface TariffService {
    TariffDto save(TariffDto dto) throws DuplicateKeyException;

    TariffDto update(TariffDto dto) throws DuplicateKeyException;

    boolean setDefault(Long tariffId);

    void delete(Long tariffId);

    Page<TariffDto> getAll(GetAllRequestParams requestParams);

    List<TariffDto> getTariffHistoryById(Long tariffId);

    List<TariffOptionProjection> getAllForOption(Long warehouseId);

    LocalDate getPrevDate(Long tariffId);
}
