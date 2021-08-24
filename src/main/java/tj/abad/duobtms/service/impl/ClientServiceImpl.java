package tj.abad.duobtms.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import tj.abad.duobtms.database.repository.ClientRepository;
import tj.abad.duobtms.database.specification.ClientSpecification;
import tj.abad.duobtms.dto.ClientDto;
import tj.abad.duobtms.exception.DuplicateException;
import tj.abad.duobtms.mapper.ClientMapper;
import tj.abad.duobtms.request.GetAllRequestParams;
import tj.abad.duobtms.service.ClientService;

@Service
@RequiredArgsConstructor
public class ClientServiceImpl implements ClientService {
    private final ClientRepository clientRepository;
    private final ClientMapper clientMapper;
    private final BCryptPasswordEncoder bCryptPasswordEncoder;

    @Override
    public ClientDto save(ClientDto dto) throws DuplicateException {
        var client = clientMapper.clientDtoToClient(dto, bCryptPasswordEncoder);
        try {
            return clientMapper.clientToClientDto(clientRepository.save(client));
        } catch (Exception e) {
            throw new DuplicateException(dto.getUsername(), dto.getCode(), null);
        }
    }

    @Override
    public ClientDto update(ClientDto dto) throws DuplicateException {
        var client = clientMapper.clientDtoToClient(dto, bCryptPasswordEncoder);
        try {
            return clientMapper.clientToClientDto(clientRepository.save(client));
        } catch (Exception e) {
            throw new DuplicateException(dto.getUsername(), dto.getCode(), null);
        }
    }

    @Override
    public void delete(Long clientId) {
        var client = clientRepository.getById(clientId);
        client.setDeleted(true);
        clientRepository.save(client);
    }

    @Override
    public Page<ClientDto> getAll(GetAllRequestParams requestParams) {
        var clients = clientRepository.findAll(ClientSpecification.getSpecification(requestParams), requestParams.page());
        return clients.map(clientMapper::clientToClientDto);
    }
}
