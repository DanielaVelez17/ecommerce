package com.icodeap.ecommerce.infrastructure.driven_adapters.local_storage;

import com.icodeap.ecommerce.domain.model.user.gateway.FileRepository;
import org.springframework.stereotype.Repository;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@Repository
public class LocalFileStorageAdapter implements FileRepository {
    private final String FOLDER = "src/main/resources/static/images/";
    private final String IMG_DEFAULT = "default.jpg";

    @Override
    public String upload(MultipartFile multipartFile) {
        try {
            if (!multipartFile.isEmpty()){
                byte [] bytes = multipartFile.getBytes();
                Path path = Paths.get(FOLDER + multipartFile.getOriginalFilename());
                Files.write(path, bytes);
                return multipartFile.getOriginalFilename();
            }
            return IMG_DEFAULT;

        } catch (IOException e) {
            throw new RuntimeException("Error guardando el archivo", e);

        }
    }

    @Override
    public void delete(String nameFile) {
        File file = new File(FOLDER + nameFile);
        file.delete();
    }
}
