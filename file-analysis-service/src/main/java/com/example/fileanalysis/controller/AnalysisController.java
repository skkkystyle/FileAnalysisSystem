package com.example.fileanalysis.controller;

import com.example.fileanalysis.model.AnalysisResult;
import com.example.fileanalysis.service.FileAnalysisService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/analysis")
public class AnalysisController {

    @Autowired
    private FileAnalysisService analysisService;

    @GetMapping("/{fileId}")
    public AnalysisResult getAnalysis(@PathVariable UUID fileId) {
        return analysisService.analyzeFile(fileId);
    }
}