package com.example.fileanalysis;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.servers.Server;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@OpenAPIDefinition(
    info = @Info(title = "File Analysis Service", version = "v1"),
    servers = {
        @Server(url = "http://localhost:8080/analysis")
    }
)

@SpringBootApplication
@EnableFeignClients
public class FileAnalysisApplication {
	public static void main(String[] args) {
		SpringApplication.run(FileAnalysisApplication.class, args);
	}
}