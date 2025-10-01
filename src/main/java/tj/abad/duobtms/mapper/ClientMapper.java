package tj.abad.duobtms.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import tj.abad.duobtms.database.model.Client;
import tj.abad.duobtms.dto.ClientDto;

import java.math.BigDecimal;

@Mapper(componentModel = "spring")
public interface ClientMapper {

    default ClientDto clientToClientDto(Client client) {
        if (client == null) {
            return null;
        }

        ClientDto.ClientDtoBuilder clientDto = ClientDto.clientDtoBuilder();

        clientDto.id(client.getId());
        clientDto.name(client.getName());
        clientDto.code(client.getCode());
        clientDto.balance(client.getBalance());
        clientDto.birthdate(client.getBirthdate());
        clientDto.address(client.getAddress());
        clientDto.createDate(client.getCreatedDate());
        clientDto.updateDate(client.getUpdatedDate());
        clientDto.username(client.getUsername());
        clientDto.phoneNumber(client.getPhoneNumber());
        clientDto.avatar(client.getAvatar());
        clientDto.creditBalance(client.getCreditBalance());

        return clientDto.build();
    }

    default Client clientDtoToClient(ClientDto clientDto) {
        if (clientDto == null) {
            return null;
        }

        Client.ClientBuilder client = Client.clientBuilder();

        client.id(clientDto.getId());
        client.name(clientDto.getName());
        client.username(clientDto.getUsername());
        client.code(clientDto.getCode());
        client.birthdate(clientDto.getBirthdate());
        client.address(clientDto.getAddress());
        client.phoneNumber(clientDto.getPhoneNumber());
        client.deleted(false);
        client.balance(clientDto.getBalance());
        client.creditBalance(BigDecimal.ZERO);

        return client.build();
    }

    @Mapping(ignore = true, target = "password")
    @Mapping(ignore = true, target = "avatar")
    @Mapping(ignore = true, target = "roles")
    @Mapping(ignore = true, target = "balance")
    Client apply(ClientDto clientDto, @MappingTarget Client client);
}
