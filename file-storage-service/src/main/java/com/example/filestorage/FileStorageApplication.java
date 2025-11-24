package com.example.filestorage;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.servers.Server;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@OpenAPIDefinition(
    info = @Info(title = "File Storage Service", version = "v1"),
    servers = {
        @Server(url = "http://localhost:8080/files")
    }
)

@SpringBootApplication
public class FileStorageApplication {
	public static void main(String[] args) {
		SpringApplication.run(FileStorageApplication.class, args);
	}
}