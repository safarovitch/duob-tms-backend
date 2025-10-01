package tj.abad.duobtms.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import tj.abad.duobtms.service.FileStorageService;

import javax.imageio.ImageIO;
import java.io.File;
import java.io.IOException;
import java.net.MalformedURLException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Objects;

@Service
@RequiredArgsConstructor
public class FileStorageServiceImpl implements FileStorageService {
    @Value("${duob-tms.files.path}")
    private String filePath;

    @Override
    public void upload(MultipartFile file, String fileName) throws IOException {
        var currentPath = new File(filePath, fileName);
        var format = Objects.requireNonNull(file.getContentType()).substring(file.getContentType().lastIndexOf("/") + 1);
        var image = ImageIO.read(file.getInputStream());
        ImageIO.write(image, format, currentPath);
    }

    @Override
    public void delete(String fileName) {
        try {
            File file = new File(filePath + "/" + fileName);
            Files.delete(file.toPath());
        } catch (Exception e) {
            System.out.println(e.getLocalizedMessage());
            System.out.println("Failed to Delete image !!");
        }
    }

    @Override
    public Resource load(String fileName) {
        try {
            var file = Paths.get(filePath).resolve(fileName);
            var resource = new UrlResource(file.toUri());
            if (resource.exists() || resource.isReadable()) {
                return resource;
            } else {
                throw new RuntimeException("Could not read the file!");
            }
        } catch (MalformedURLException e) {
            e.printStackTrace();
        }
        return null;
    }
}
