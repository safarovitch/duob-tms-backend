package tj.abad.duobtms.service;

import tj.abad.duobtms.dto.ExchangeDto;

import java.util.List;

public interface ExchangeService {
    ExchangeDto save(ExchangeDto dto);

    ExchangeDto update(ExchangeDto dto);

    void delete(Long exchangeId);

    List<ExchangeDto> getAll();
}
