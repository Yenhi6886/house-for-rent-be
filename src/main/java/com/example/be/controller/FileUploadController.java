package com.example.be.controller;

import com.example.be.dto.response.ApiResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

@RestController
@RequestMapping("/api/upload")
@CrossOrigin(origins = "*", maxAge = 3600)
public class FileUploadController {

    private static final String UPLOAD_DIR = "src/main/resources/static/images/";

    @PostMapping("/avatar")
    @PreAuthorize("hasRole('USER') or hasRole('HOST') or hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<String>> uploadAvatar(@RequestParam("file") MultipartFile file) {
        try {
            if (file.isEmpty()) {
                return ResponseEntity.badRequest()
                        .body(ApiResponse.error("Vui lòng chọn file để upload."));
            }

            // Kiểm tra định dạng file
            String contentType = file.getContentType();
            if (contentType == null || !contentType.startsWith("image/")) {
                return ResponseEntity.badRequest()
                        .body(ApiResponse.error("Chỉ chấp nhận file hình ảnh."));
            }

            // Kiểm tra kích thước file (max 10MB)
            if (file.getSize() > 10 * 1024 * 1024) {
                return ResponseEntity.badRequest()
                        .body(ApiResponse.error("File không được vượt quá 10MB."));
            }

            // Tạo thư mục nếu chưa tồn tại
            File uploadDirFile = new File(UPLOAD_DIR);
            if (!uploadDirFile.exists()) {
                uploadDirFile.mkdirs();
            }

            // Tạo tên file unique
            String originalFilename = file.getOriginalFilename();
            String extension = originalFilename != null ? originalFilename.substring(originalFilename.lastIndexOf("."))
                    : ".jpg";
            String filename = UUID.randomUUID().toString() + extension;

            // Lưu file
            Path filepath = Paths.get(UPLOAD_DIR + filename);
            Files.write(filepath, file.getBytes());

            // Trả về URL để access file
            String fileUrl = "/images/" + filename;

            return ResponseEntity.ok(ApiResponse.success("Upload thành công!", fileUrl));

        } catch (IOException e) {
            return ResponseEntity.badRequest()
                    .body(ApiResponse.error("Lỗi khi upload file: " + e.getMessage()));
        }
    }
}
