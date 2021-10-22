package tj.abad.duobtms.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import tj.abad.duobtms.database.model.Exchange;
import tj.abad.duobtms.dto.ExchangeDto;

@Mapper
public interface ExchangeMapper {
    Exchange fromExchangeDtoToExchange(ExchangeDto exchangeDto);

    ExchangeDto fromExchangeToExchangeDto(Exchange exchange);

    Exchange apply(ExchangeDto exchangeDto, @MappingTarget Exchange exchange);

}
