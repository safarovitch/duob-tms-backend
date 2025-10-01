package tj.abad.duobtms.mapper;


import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import tj.abad.duobtms.database.model.Provider;
import tj.abad.duobtms.dto.ProviderDto;

@Mapper(componentModel = "spring")
public interface ProviderMapper {
    @InheritInverseConfiguration
    ProviderDto providerToProviderDto(Provider provider);

    Provider providerDtoToProvider(ProviderDto providerDto);
}
