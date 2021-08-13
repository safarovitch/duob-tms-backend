package tj.abad.duobtms.mapper;

import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
import tj.abad.duobtms.database.model.User;
import tj.abad.duobtms.dto.UserDto;

@Mapper
public interface UserMapper {
    public static final UserMapper INSTANCE = Mappers.getMapper(UserMapper.class);

    @InheritInverseConfiguration
    UserDto userToUserDto(User user);
    User userDtoToUser(UserDto userDto);
}
