package tj.abad.duobtms.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import tj.abad.duobtms.database.model.Provider;
import tj.abad.duobtms.database.model.Role;
import tj.abad.duobtms.database.repository.ProviderRepository;
import tj.abad.duobtms.database.repository.RoleRepository;
import tj.abad.duobtms.database.specification.EmployeeSpecification;
import tj.abad.duobtms.database.specification.ProviderSpecification;
import tj.abad.duobtms.dto.ProviderDto;
import tj.abad.duobtms.mapper.ProviderMapper;
import tj.abad.duobtms.request.GetAllRequestParams;
import tj.abad.duobtms.service.ProviderService;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProviderServiceImpl implements ProviderService {
    private final ProviderRepository providerRepository;
    private final ProviderMapper providerMapper;

    @Override
    public ProviderDto create(ProviderDto providerDto) {
        Provider provider = providerMapper.providerDtoToProvider(providerDto);
        providerRepository.save(provider);
        return providerMapper.providerToProviderDto(provider);
    }

    @Override
    public Optional<ProviderDto> update(Long id, ProviderDto newProviderDto) {

        return providerRepository.findById(id)
                .map(oldProvider->{
                    oldProvider.apply(providerMapper.providerDtoToProvider(newProviderDto));
                    return providerMapper.providerToProviderDto(providerRepository.save(oldProvider));
                });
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
