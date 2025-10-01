package tj.abad.duobtms.mapper;

import org.mapstruct.Mapper;
import tj.abad.duobtms.database.model.User;
import tj.abad.duobtms.dto.UserDto;

import java.util.List;

@Mapper(componentModel = "spring")
public interface UserMapper {
    UserDto userToUserDto(User user);

    List<UserDto> userToUserDtoList(List<User> users);

    User userDtoToUser(UserDto userDto);
}
