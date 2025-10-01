package com.project.backr.service.impl;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import com.project.backr.service.FileStorageService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class FileStorageServiceImpl implements FileStorageService {
    private final Cloudinary cloudinary;

    @Override
    public String uploadFile(MultipartFile file) {
        try {
            // Melakukan proses upload ke Cloudinary
            Map<?, ?> uploadResult = cloudinary.uploader().upload(file.getBytes(), ObjectUtils.emptyMap());

            // Mengambil URL secure dari hasil upload
            return uploadResult.get("secure_url").toString();
        } catch (IOException e) {
            // Melempar exception jika terjadi error saat upload
            throw new RuntimeException("Failed to upload file to Cloudinary", e);
        }
    }
}
