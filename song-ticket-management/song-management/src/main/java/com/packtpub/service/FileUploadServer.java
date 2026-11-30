package com.packtpub.service;

import java.io.IOException;
import org.springframework.web.multipart.MultipartFile;

public interface FileUploadServer {

    String uploadFile(MultipartFile file) throws IOException;

}