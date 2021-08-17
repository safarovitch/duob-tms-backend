package tj.abad.duobtms.mapper;

import org.mapstruct.Mapper;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import tj.abad.duobtms.database.model.Client;
import tj.abad.duobtms.dto.ClientDto;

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
        clientDto.birthDate(client.getBirthDate());
        clientDto.address(client.getAddress());
        clientDto.createDate(client.getCreatedDate());
        clientDto.updateDate(client.getUpdatedDate());
        clientDto.username(client.getUsername());
        clientDto.phoneNumber(client.getPhoneNumber());
        clientDto.amount(client.getAmount());
        clientDto.placeNumber(client.getPlaceNumber());

        return clientDto.build();
    }

    default Client clientDtoToClient(ClientDto clientDto, BCryptPasswordEncoder passwordEncoder) {
        if (clientDto == null) {
            return null;
        }

        Client.ClientBuilder client = Client.clientBuilder();

        client.id(clientDto.getId());
        client.name(clientDto.getName());
        client.username(clientDto.getUsername());
        client.code(clientDto.getCode());
        client.birthDate(clientDto.getBirthDate());
        client.address(clientDto.getAddress());
        client.phoneNumber(clientDto.getPhoneNumber());
        client.deleted(false);
        if (clientDto.getPassword() != null) {
            client.password(passwordEncoder.encode(clientDto.getPassword()));
        }
        client.balance(clientDto.getBalance());

        return client.build();
    }
}
