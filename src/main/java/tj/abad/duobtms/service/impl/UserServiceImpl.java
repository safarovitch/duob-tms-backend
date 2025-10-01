package tj.abad.duobtms.service.impl;

import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.RandomStringUtils;
import org.springframework.core.io.Resource;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import tj.abad.duobtms.database.repository.RoleRepository;
import tj.abad.duobtms.database.repository.UserRepository;
import tj.abad.duobtms.dto.RoleDto;
import tj.abad.duobtms.dto.UserDto;
import tj.abad.duobtms.mapper.UserMapper;
import tj.abad.duobtms.request.ChangePasswordRequest;
import tj.abad.duobtms.response.ImageResponse;
import tj.abad.duobtms.service.FileStorageService;
import tj.abad.duobtms.service.UserService;

import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final UserMapper userMapper;
    private final FileStorageService fileStorageService;
    private final BCryptPasswordEncoder bCryptPasswordEncoder;

    @Override
    public UserDto save(UserDto userDto) throws DuplicateKeyException {
        try {
            var user = userRepository.save(userMapper.userDtoToUser(userDto));
            return userMapper.userToUserDto(user);
        } catch (DataIntegrityViolationException e) {
            throw new DuplicateKeyException(userDto.getUsername());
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

    @Override
    public ImageResponse uploadProfileImage(MultipartFile file, Long userId) {
        var user = userRepository.getById(userId);
        var fileName = RandomStringUtils.random(10, true, true);
        try {
            fileStorageService.upload(file, fileName);
        } catch (IOException e) {
            e.printStackTrace();
        }
        user.setAvatar(fileName);
        userRepository.save(user);
        return new ImageResponse(fileName);
    }

    @Override
    public void deleteProfileImage(String fileName, Long userId) {
        fileStorageService.delete(fileName);
        var user = userRepository.getById(userId);
        user.setAvatar(null);
        userRepository.save(user);
    }

    @Override
    public Resource loadProfileImage(String fileName) {
        return fileStorageService.load(fileName);
    }

    @Override
    public void changePassword(ChangePasswordRequest changePasswordRequest, Long userId) {
        var user = userRepository.getById(userId);
        if (bCryptPasswordEncoder.matches(changePasswordRequest.getOldPassword(), user.getPassword())) {
            user.setPassword(bCryptPasswordEncoder.encode(changePasswordRequest.getNewPassword()));
            userRepository.save(user);
        } else {
            throw new BadCredentialsException("Неправильный пароль");
        }
    }
}
