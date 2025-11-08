package com.winemarket.service;

import java.io.*;
import java.nio.file.*;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class StorageService {

    private final Path uploadsRoot = Paths.get("uploads");

    public StorageService() throws IOException {
        Files.createDirectories(uploadsRoot);
    }

    public String store(MultipartFile file) throws IOException {
        String original = file.getOriginalFilename();
        String name = System.currentTimeMillis() + "-" + (original == null ? "file" : original.replaceAll("[^a-zA-Z0-9.\\-_]", "_"));
        Path out = uploadsRoot.resolve(name);
        try (InputStream in = file.getInputStream()){
            Files.copy(in, out, StandardCopyOption.REPLACE_EXISTING);
        }
        // Return a relative URL that the static resources mapping can serve if configured
        return "/uploads/" + name;
    }
}
