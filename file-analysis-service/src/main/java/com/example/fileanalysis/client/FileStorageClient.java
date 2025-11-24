package com.example.fileanalysis.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.UUID;

@FeignClient(name = "file-storage-service", url = "${filestorage.url}")
public interface FileStorageClient {
    @GetMapping("/files/{id}")
    String getFileContent(@PathVariable UUID id);
}