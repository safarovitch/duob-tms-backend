package tj.abad.duobtms.service;

import tj.abad.duobtms.dto.RoleDto;
import tj.abad.duobtms.dto.UserDto;

import java.util.List;

public interface UserService {
    UserDto save(UserDto userDto);

    List<UserDto> getAll();

    List<RoleDto> getAllRoles();
}
