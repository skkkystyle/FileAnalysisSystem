package com.example.filestorage.controller;

import com.example.filestorage.exception.FileNotFoundException;
import com.example.filestorage.model.StoredFile;
import com.example.filestorage.repository.FileRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/files")
public class FileController {

    @Autowired
    private FileRepository fileRepository;

    @PostMapping("/upload")
    public ResponseEntity<UUID> uploadFile(@RequestBody String content) throws NoSuchAlgorithmException {
        String hash = calculateHash(content);

        Optional<StoredFile> existing = fileRepository.findByHash(hash);
        if (existing.isPresent()) {
            return ResponseEntity.ok(existing.get().getId());
        }

        StoredFile file = new StoredFile();
        file.setId(UUID.randomUUID());
        file.setName("file_" + file.getId());
        file.setHash(hash);
        file.setContent(content);

        fileRepository.save(file);

        return ResponseEntity.ok(file.getId());
    }

    @GetMapping("/{id}")
    public ResponseEntity<String> getFileContent(@PathVariable UUID id) {
        return fileRepository.findById(id)
                .map(file -> ResponseEntity.ok(file.getContent()))
                .orElseThrow(() -> new FileNotFoundException("Файл с ID " + id + " не найден"));
    }

    private String calculateHash(String content) throws NoSuchAlgorithmException {
        MessageDigest digest = MessageDigest.getInstance("SHA-256");
        byte[] hashBytes = digest.digest(content.getBytes());
        StringBuilder hexString = new StringBuilder();

        for (byte b : hashBytes) {
            String hex = Integer.toHexString(0xff & b);
            if (hex.length() == 1) hexString.append('0');
            hexString.append(hex);
        }

        return hexString.toString();
    }
}