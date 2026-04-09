package com.example.backend15.service;

import java.io.File;
import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.example.backend15.entity.FileData;
import com.example.backend15.repository.FileRepository;

@Service
public class FileService {

    @Autowired
    private FileRepository repo;

    private final String FOLDER_PATH = "uploads/";

    public String uploadFile(MultipartFile file) throws IOException {

        File dir = new File(FOLDER_PATH);
        if (!dir.exists()) dir.mkdirs();

        String filePath = FOLDER_PATH + file.getOriginalFilename();
        file.transferTo(new File(filePath));

        FileData data = new FileData(
                file.getOriginalFilename(),
                file.getContentType(),
                filePath
        );

        repo.save(data);

        return "File Uploaded Successfully";
    }
}