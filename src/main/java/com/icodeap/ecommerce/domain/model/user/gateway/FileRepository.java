package com.icodeap.ecommerce.domain.model.user.gateway;

import org.springframework.web.multipart.MultipartFile;

public interface FileRepository {
    String upload(MultipartFile multipartFile);
    void delete(String nameFile);
}
