package tj.abad.duobtms.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tj.abad.duobtms.database.repository.ExchangeRepository;
import tj.abad.duobtms.dto.ExchangeDto;
import tj.abad.duobtms.mapper.ExchangeMapper;
import tj.abad.duobtms.service.ExchangeService;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ExchangeServiceImpl implements ExchangeService {
    private final ExchangeRepository exchangeRepository;
    private final ExchangeMapper exchangeMapper;

    @Override
    public ExchangeDto save(ExchangeDto dto) {
        var exchange = exchangeRepository.getByUnit(dto.getUnit());
        if (exchange != null) {
            dto.setId(exchange.getId());
            return exchangeMapper.fromExchangeToExchangeDto(exchangeRepository.save(exchangeMapper.apply(dto, exchange)));
        } else {
            return exchangeMapper.fromExchangeToExchangeDto(exchangeRepository.save(exchangeMapper.fromExchangeDtoToExchange(dto)));
        }
    }

    @Override
    public ExchangeDto update(ExchangeDto dto) {
        return exchangeMapper.fromExchangeToExchangeDto(exchangeRepository.save(exchangeMapper.apply(dto, exchangeRepository.getById(dto.getId()))));
    }

    @Override
    public void delete(Long exchangeId) {
        exchangeRepository.deleteById(exchangeId);
    }

    @Override
    public List<ExchangeDto> getAll() {
        return exchangeRepository.findAll().stream().map(exchangeMapper::fromExchangeToExchangeDto).collect(Collectors.toList());
    }
}
