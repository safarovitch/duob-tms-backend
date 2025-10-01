package tj.abad.duobtms.service;

import org.springframework.core.io.Resource;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

public interface FileStorageService {
    void upload(MultipartFile file, String fileName) throws IOException;

    void delete(String fileName);

    Resource load(String fileName);

}
