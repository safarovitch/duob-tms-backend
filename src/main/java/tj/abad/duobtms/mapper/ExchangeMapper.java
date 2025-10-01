package tj.abad.duobtms.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.Mappings;
import tj.abad.duobtms.database.model.Exchange;
import tj.abad.duobtms.database.model.ExchangeTransaction;
import tj.abad.duobtms.dto.ExchangeDto;
import tj.abad.duobtms.request.ExchangeTransactionRequest;
import tj.abad.duobtms.response.ExchangeTransactionResponse;

@Mapper
public interface ExchangeMapper {
    Exchange fromExchangeDtoToExchange(ExchangeDto exchangeDto);

    ExchangeDto fromExchangeToExchangeDto(Exchange exchange);

    Exchange apply(ExchangeDto exchangeDto, @MappingTarget Exchange exchange);

    @Mappings({
            @Mapping(target = "id", ignore = true),
            @Mapping(target = "createdDate", ignore = true),
            @Mapping(target = "createdBy", ignore = true),
            @Mapping(target = "warehouse", ignore = true)
    })
    ExchangeTransaction toEntity(ExchangeTransactionRequest request);

    @Mappings({
            @Mapping(source = "createdBy.name", target = "createdBy"),
            @Mapping(source = "warehouse.name", target = "warehouseName")
    })
    ExchangeTransactionResponse toResponse(ExchangeTransaction entity);

}
