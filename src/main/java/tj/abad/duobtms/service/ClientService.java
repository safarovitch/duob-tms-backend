package tj.abad.duobtms.service;

import org.springframework.data.domain.Page;
import tj.abad.duobtms.dto.ClientDto;
import tj.abad.duobtms.request.GetAllRequestParams;

public interface ClientService {
    ClientDto save(ClientDto dto);
    ClientDto update(ClientDto dto);
    void delete(Long clientId);
    Page<ClientDto> getAll(GetAllRequestParams requestParams);

}
