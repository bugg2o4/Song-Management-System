package com.packtpub.service;

import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/file")
public class FileController {

    private final FileUploadServer fileUploadServer;

    public FileController(FileUploadServer fileUploadService) {
        this.fileUploadServer = fileUploadService;
    }

    @PostMapping("/upload")
    public Map<String, Object> uploadFile(
            @RequestParam("file") MultipartFile file)
            throws IOException {

        String filename = fileUploadServer.uploadFile(file);

        Map<String, Object> result = new LinkedHashMap<>();
        result.put("result", "uploaded");
        result.put("filename", filename);

        return result;
    }
}