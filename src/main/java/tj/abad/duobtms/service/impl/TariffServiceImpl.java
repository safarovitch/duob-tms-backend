package tj.abad.duobtms.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import tj.abad.duobtms.database.repository.TariffRepository;
import tj.abad.duobtms.database.specification.TariffSpecification;
import tj.abad.duobtms.dto.TariffDto;
import tj.abad.duobtms.mapper.TariffMapper;
import tj.abad.duobtms.request.GetAllRequestParams;
import tj.abad.duobtms.service.TariffService;

@Service
@RequiredArgsConstructor
public class TariffServiceImpl implements TariffService {
    private final TariffRepository tariffRepository;
    private final TariffMapper tariffMapper;

    @Override
    public TariffDto save(TariffDto dto) {
        var product = tariffMapper.tariffDtoToTariff(dto);
        return tariffMapper.tariffToTariffDto(tariffRepository.save(product));
    }

    @Override
    public TariffDto update(TariffDto dto) {
        var product = tariffMapper.tariffDtoToTariff(dto);
        return tariffMapper.tariffToTariffDto(tariffRepository.save(product));
    }

    @Override
    public void delete(Long tariffId) {
        tariffRepository.deleteById(tariffId);
    }

    @Override
    public Page<TariffDto> getAll(GetAllRequestParams requestParams) {
        return tariffRepository.findAll(TariffSpecification.getSpecification(requestParams), requestParams.page()).map(tariffMapper::tariffToTariffDto);
    }
}
