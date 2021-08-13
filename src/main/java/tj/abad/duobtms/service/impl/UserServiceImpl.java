package tj.abad.duobtms.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tj.abad.duobtms.database.repository.RoleRepository;
import tj.abad.duobtms.database.repository.UserRepository;
import tj.abad.duobtms.dto.RoleDto;
import tj.abad.duobtms.dto.UserDto;
import tj.abad.duobtms.mapper.UserMapper;
import tj.abad.duobtms.service.UserService;

import java.util.List;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;

    @Override
    public UserDto save(UserDto userDto) {
        var user = userRepository.save(UserMapper.INSTANCE.userDtoToUser(userDto));
        return UserMapper.INSTANCE.userToUserDto(user);
    }

    @Override
    public List<UserDto> getAll() {
        var users = userRepository.findAll();
        return users.stream().map(UserMapper.INSTANCE::userToUserDto).collect(Collectors.toList());
    }

    @Override
    public List<RoleDto> getAllRoles() {
        return roleRepository.findAll().stream().map(role ->
                new RoleDto(role.getId(), role.getName())).collect(Collectors.toList());
    }


}
