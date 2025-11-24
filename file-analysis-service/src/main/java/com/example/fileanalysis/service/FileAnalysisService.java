package com.example.fileanalysis.service;

import com.example.fileanalysis.client.FileStorageClient;
import com.example.fileanalysis.exception.FeignClientException;
import com.example.fileanalysis.model.AnalysisResult;
import com.example.fileanalysis.repository.AnalysisRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.UUID;

@Slf4j
@Service
public class FileAnalysisService {

    @Autowired
    private FileStorageClient fileStorageClient;

    @Autowired
    private AnalysisRepository analysisRepo;

    private static final String WORD_CLOUD_API_URL = "https://quickchart.io/wordcloud";

    public AnalysisResult analyzeFile(UUID fileId) {
        try {
            String content = fileStorageClient.getFileContent(fileId);

            AnalysisResult result = new AnalysisResult();
            result.setFileId(fileId);
            result.setWordCount(countWords(content));
            result.setCharCount(countChars(content));
            result.setSentenceCount(countSentences(content));
            result.setWordCloudImageUrl(generateWordCloudUrl(content));

            return analysisRepo.save(result);
        } catch (Exception e) {
            log.error("Ошибка при получении файла {}", fileId, e);
            throw new FeignClientException("Не удалось получить файл из хранилища");
        }
    }

    private int countWords(String text) {
        return text.trim().isEmpty() ? 0 : text.split("\\s+").length;
    }

    private int countChars(String text) {
        return text.length();
    }

    private int countSentences(String text) {
        return text.trim().isEmpty() ? 0 : text.split("[.!?]").length;
    }

    private String generateWordCloudUrl(String text) {
        return String.format("%s?text=%s", WORD_CLOUD_API_URL, text);
    }
}