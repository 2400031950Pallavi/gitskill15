package com.example.backend15.entity;

import jakarta.persistence.*;

@Entity
public class FileData {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String type;
    private String path;

    public FileData() {}

    public FileData(String name, String type, String path) {
        this.name = name;
        this.type = type;
        this.path = path;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public String getType() { return type; }
    public String getPath() { return path; }

    public void setName(String name) { this.name = name; }
    public void setType(String type) { this.type = type; }
    public void setPath(String path) { this.path = path; }
}