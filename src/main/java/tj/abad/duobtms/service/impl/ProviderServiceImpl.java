package tj.abad.duobtms.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import tj.abad.duobtms.database.model.Provider;
import tj.abad.duobtms.database.repository.ProviderRepository;
import tj.abad.duobtms.database.specification.ProviderSpecification;
import tj.abad.duobtms.dto.ProviderDto;
import tj.abad.duobtms.exception.DuplicateException;
import tj.abad.duobtms.mapper.ProviderMapper;
import tj.abad.duobtms.request.GetAllRequestParams;
import tj.abad.duobtms.service.ProviderService;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ProviderServiceImpl implements ProviderService {
    private final ProviderRepository providerRepository;
    private final ProviderMapper providerMapper;

    @Override
    public ProviderDto create(ProviderDto providerDto) throws DuplicateException {
        Provider provider = providerMapper.providerDtoToProvider(providerDto);
        try {
            providerRepository.save(provider);
            return providerMapper.providerToProviderDto(provider);
        } catch (DataIntegrityViolationException e) {
            throw new DuplicateException(null, providerDto.getCode(), null);
        }
    }

    @Override
    public Optional<ProviderDto> update(Long id, ProviderDto newProviderDto) throws DuplicateException {
        try {
            return providerRepository.findById(id)
                    .map(oldProvider -> {
                        oldProvider.apply(providerMapper.providerDtoToProvider(newProviderDto));
                        return providerMapper.providerToProviderDto(providerRepository.save(oldProvider));
                    });
        } catch (DataIntegrityViolationException e) {
            throw new DuplicateException(null, newProviderDto.getCode(), null);
        }
    }

    @Override
    public void delete(Long id) {
        providerRepository.deleteById(id);
    }

    @Override
    public Page<ProviderDto> getAll(GetAllRequestParams requestParams) {


        var providers = providerRepository.findAll(ProviderSpecification.getSpecification(requestParams), requestParams.page());
        return providers.map(providerMapper::providerToProviderDto);
    }

    @Override
    public Optional<ProviderDto> getById(Long id) {
        return providerRepository.findById(id).map(providerMapper::providerToProviderDto);
    }

}
