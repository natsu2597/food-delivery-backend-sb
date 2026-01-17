package com.redastire.zomatobackend.services;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
@AllArgsConstructor
public class ImageUploadService {
    private final Cloudinary cloudinary;

    public List<String> uploadImages(List<MultipartFile> files) {
        try {
            List<String> urls = new ArrayList<>();

            for (MultipartFile file : files) {
                Map upload = cloudinary.uploader().upload(
                        file.getBytes(),
                        ObjectUtils.asMap("folder", "zomato/menu")
                );
                urls.add(upload.get("secure_url").toString());
            }

            return urls;
        } catch (IOException e) {
            throw new RuntimeException("Cloudinary upload failed", e);
        }
    }

}
