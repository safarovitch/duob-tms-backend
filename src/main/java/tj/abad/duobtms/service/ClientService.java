package tj.abad.duobtms.service;

import org.springframework.data.domain.Page;
import tj.abad.duobtms.dto.ClientDto;
import tj.abad.duobtms.exception.DuplicateException;
import tj.abad.duobtms.request.GetAllRequestParams;

public interface ClientService {
    ClientDto save(ClientDto dto) throws DuplicateException;

    ClientDto update(ClientDto dto) throws DuplicateException;

    void delete(Long clientId);

    Page<ClientDto> getAll(GetAllRequestParams requestParams);

    ClientDto getById(Long clientId);
}
