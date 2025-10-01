package tj.abad.duobtms.service;

import org.springframework.core.io.Resource;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.web.multipart.MultipartFile;
import tj.abad.duobtms.dto.RoleDto;
import tj.abad.duobtms.dto.UserDto;
import tj.abad.duobtms.request.ChangePasswordRequest;
import tj.abad.duobtms.response.ImageResponse;

import java.util.List;

public interface UserService {
    UserDto save(UserDto userDto) throws DuplicateKeyException;

    List<UserDto> getAll();

    List<RoleDto> getAllRoles();

    ImageResponse uploadProfileImage(MultipartFile file, Long userId);

    void deleteProfileImage(String fileName, Long userId);

    Resource loadProfileImage(String fileName);

    void changePassword(ChangePasswordRequest changePasswordRequest, Long userId);
}
