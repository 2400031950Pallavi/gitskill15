package com.example.backend15.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.backend15.entity.FileData;

public interface FileRepository extends JpaRepository<FileData, Long> {
}