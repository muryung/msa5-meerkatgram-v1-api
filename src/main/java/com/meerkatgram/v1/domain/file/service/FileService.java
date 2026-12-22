package com.meerkatgram.v1.domain.file.service;

import com.meerkatgram.v1.domain.file.response.FileResponseDTO;
import com.meerkatgram.v1.global.minio.MinioManager;
import com.meerkatgram.v1.global.minio.config.MinioProperties;
import com.meerkatgram.v1.global.minio.constant.ImageType;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
@RequiredArgsConstructor
public class FileService {
    private final MinioManager minioManager;
    private final MinioProperties minioProperties;

    public FileResponseDTO uploadProfile(MultipartFile file) {
        return this.uploadFile(minioProperties.minioProfilePath(), file);
    }

    private FileResponseDTO uploadFile(String filePath, MultipartFile file) {
        // 파일 검증
        ImageType imageType = minioManager.validateImage(file);

        // 파일 경로(Object) 생성
        String objectKey = minioManager.generateObjectKey(filePath, imageType);

        // 파일 서버로 업로드
        minioManager.uploadFile(objectKey, file, imageType);

        return FileResponseDTO.from(minioManager.createMinioObjectUri(objectKey));
    }
}
