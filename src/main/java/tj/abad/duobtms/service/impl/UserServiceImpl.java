package tj.abad.duobtms.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import tj.abad.duobtms.database.repository.RoleRepository;
import tj.abad.duobtms.database.repository.UserRepository;
import tj.abad.duobtms.dto.RoleDto;
import tj.abad.duobtms.dto.UserDto;
import tj.abad.duobtms.exception.DuplicateException;
import tj.abad.duobtms.mapper.UserMapper;
import tj.abad.duobtms.service.UserService;

import java.util.List;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final UserMapper userMapper;

    @Override
    public UserDto save(UserDto userDto) throws DuplicateException {
        try {
            var user = userRepository.save(userMapper.userDtoToUser(userDto));
            return userMapper.userToUserDto(user);
        } catch (DataIntegrityViolationException e) {
            throw new DuplicateException(userDto.getUsername(), null, null);
        }
    }

    @Override
    public List<UserDto> getAll() {
        var users = userRepository.findAll();
        return userMapper.userToUserDtoList(users);
    }

    @Override
    public List<RoleDto> getAllRoles() {
        return roleRepository.findAll().stream().map(role ->
                new RoleDto(role.getId(), role.getName())).collect(Collectors.toList());
    }


}
