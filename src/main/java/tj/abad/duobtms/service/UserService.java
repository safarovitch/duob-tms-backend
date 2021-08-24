package tj.abad.duobtms.service;

import tj.abad.duobtms.dto.RoleDto;
import tj.abad.duobtms.dto.UserDto;
import tj.abad.duobtms.exception.DuplicateException;

import java.util.List;

public interface UserService {
    UserDto save(UserDto userDto) throws DuplicateException;

    List<UserDto> getAll();

    List<RoleDto> getAllRoles();
}
