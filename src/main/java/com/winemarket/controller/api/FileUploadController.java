package com.winemarket.controller.api;

import java.io.IOException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import com.winemarket.service.StorageService;
import com.winemarket.dto.FileUploadResponse;

@RestController
@RequestMapping("/api/upload")
public class FileUploadController {

    private final StorageService storageService;
    public FileUploadController(StorageService storageService){ this.storageService = storageService; }

    @PostMapping("/image")
    public ResponseEntity<?> uploadImage(@RequestParam("file") MultipartFile file) {
        try {
            String url = storageService.store(file);
            return ResponseEntity.ok(new FileUploadResponse(url));
        } catch (IOException e){
            return ResponseEntity.status(500).body("Could not store file");
        }
    }
}
