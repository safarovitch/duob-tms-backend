package tj.abad.duobtms.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import tj.abad.duobtms.database.model.Provider;
import tj.abad.duobtms.database.projection.ProviderOptionProjection;
import tj.abad.duobtms.database.repository.ProviderRepository;
import tj.abad.duobtms.database.specification.ProviderSpecification;
import tj.abad.duobtms.dto.ProviderDto;
import tj.abad.duobtms.mapper.ProviderMapper;
import tj.abad.duobtms.request.GetAllRequestParams;
import tj.abad.duobtms.service.ProviderService;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ProviderServiceImpl implements ProviderService {
    private final ProviderRepository repository;
    private final ProviderMapper mapper;

    @Override
    public ProviderDto create(ProviderDto providerDto) throws DuplicateKeyException {
        Provider provider = mapper.providerDtoToProvider(providerDto);
        try {
            repository.save(provider);
            return mapper.providerToProviderDto(provider);
        } catch (DataIntegrityViolationException e) {
            throw new DuplicateKeyException(providerDto.getCode());
        }
    }

    @Override
    public Optional<ProviderDto> update(Long id, ProviderDto newProviderDto) throws DuplicateKeyException {
        try {
            return repository.findById(id)
                    .map(oldProvider -> {
                        oldProvider.apply(mapper.providerDtoToProvider(newProviderDto));
                        return mapper.providerToProviderDto(repository.save(oldProvider));
                    });
        } catch (DataIntegrityViolationException e) {
            throw new DuplicateKeyException(newProviderDto.getCode());
        }
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }

    @Override
    public Page<ProviderDto> getAll(GetAllRequestParams requestParams) {
        var providers = repository.findAll(ProviderSpecification.getSpecification(requestParams), requestParams.page());
        return providers.map(mapper::providerToProviderDto);
    }

    @Override
    public Optional<ProviderDto> getById(Long id) {
        return repository.findById(id).map(mapper::providerToProviderDto);
    }

    @Override
    public List<ProviderOptionProjection> getAllForOption() {
        return repository.findAllProjectedBy(ProviderOptionProjection.class);
    }

}
