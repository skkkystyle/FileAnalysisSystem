package com.example.filestorage.repository;

import com.example.filestorage.model.StoredFile;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface FileRepository extends JpaRepository<StoredFile, UUID> {
    Optional<StoredFile> findByHash(String hash);
}