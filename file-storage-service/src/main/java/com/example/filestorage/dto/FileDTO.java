package com.example.filestorage.dto;

import lombok.Data;

import java.util.UUID;

@Data
public class FileDTO {
    private UUID id;
    private String name;
    private String hash;
    private String content;
}