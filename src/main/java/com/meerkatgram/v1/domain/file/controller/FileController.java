package com.meerkatgram.v1.domain.file.controller;

import com.meerkatgram.v1.domain.file.response.FileResponseDTO;
import com.meerkatgram.v1.domain.file.service.FileService;
import com.meerkatgram.v1.global.response.GlobalResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/files")
public class FileController {
    private final FileService fileService;

    @PreAuthorize("isAnonymous()") // 비인증 요청만 통과
    @PostMapping("/users/profiles")
    public ResponseEntity<GlobalResponseDTO<FileResponseDTO>> uploadProfile(@ModelAttribute MultipartFile file) {
        return ResponseEntity.ok(GlobalResponseDTO.success(fileService.uploadProfile(file)));
    }
}
