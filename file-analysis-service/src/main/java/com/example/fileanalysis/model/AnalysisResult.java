package com.example.fileanalysis.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AnalysisResult {
    @Id
    private UUID fileId;
    private int wordCount;
    private int charCount;
    private int sentenceCount;
    private String wordCloudImageUrl;
}