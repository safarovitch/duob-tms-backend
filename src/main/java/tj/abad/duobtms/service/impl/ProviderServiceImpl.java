package tj.abad.duobtms.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tj.abad.duobtms.database.model.Provider;
import tj.abad.duobtms.database.repository.ProviderRepository;
import tj.abad.duobtms.dto.ProviderDto;
import tj.abad.duobtms.mapper.ProviderMapper;
import tj.abad.duobtms.service.ProviderService;

import java.util.List;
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
    public ProviderDto update(ProviderDto providerDto) {
        Provider provider = providerRepository.getById(providerDto.getId());
        apply(provider, providerDto);
        providerRepository.save(provider);
        return providerMapper.providerToProviderDto(provider);
    }

    @Override
    public void delete(Long id) {
        Provider provider = providerRepository.getById(id);
        provider.setDeleted(true);
        providerRepository.save(provider);
    }

    @Override
    public List<Provider> getAll() {

        List<Provider> allProviders = providerRepository.findAll();

        List<Provider> result = allProviders.stream()
                .filter(el -> !el.isDeleted())
                .collect(Collectors.toList());

        return result;
    }

    @Override
    public ProviderDto getById(Long id, boolean isDeleted) {
        Provider provider = providerRepository.getById(id);

        return (provider.isDeleted() ? null : providerMapper.providerToProviderDto(provider));
    }

    public void apply(Provider newProvider, ProviderDto providerDto) {
        newProvider.setId(providerDto.getId());
        newProvider.setName(providerDto.getName());
        newProvider.setCode(providerDto.getCode());
        newProvider.setAddress(providerDto.getAddress());
        newProvider.setPhoneNumber(providerDto.getPhoneNumber());
    }
}
