package com.GenAi.resume_analyzer.controller;

import com.GenAi.resume_analyzer.dto.AnalysisResponse;
import com.GenAi.resume_analyzer.service.AiService;
import com.GenAi.resume_analyzer.service.PdfService;

import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/resume")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class ResumeController {

    private final PdfService pdfService;
    private final AiService aiService;

    @PostMapping("/analyze")
    public AnalysisResponse analyze(
            @RequestParam("file") MultipartFile file)
            throws Exception {

                System.out.println("Controller reached");
        String resumeText = pdfService.extractText(file);

        return aiService.analyzeResume(resumeText);
    }
}