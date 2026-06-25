package com.GenAi.resume_analyzer.service;

import com.GenAi.resume_analyzer.dto.AnalysisResponse;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class AiService {

    private final String geminiApiKey;

    private final WebClient webClient =
            WebClient.builder().build();

    private final ObjectMapper mapper =
            new ObjectMapper();

    public AnalysisResponse analyzeResume(String resumeText) throws Exception {

        String prompt = """
You are an ATS Resume Analyzer.

Analyze the following resume for a Java Backend Developer role.

Return ONLY valid JSON.

{
  "skillsFound": [],
  "missingSkills": [],
  "suggestions": []
}

Rules:

- Skills should be technical only.
- Missing skills should improve employability.
- Suggestions should be short.
- Do NOT return markdown.
- Do NOT return explanation.

Resume:

%s
""".formatted(resumeText);

        Map<String, Object> body = Map.of(
                "contents",
                List.of(
                        Map.of(
                                "parts",
                                List.of(
                                        Map.of("text", prompt)
                                )
                        )
                )
        );

        String url =
                "https://generativelanguage.googleapis.com/v1beta/models/gemini-2.5-flash-lite:generateContent?key="
                        + geminiApiKey;

        String response = webClient.post()
                .uri(url)
                .bodyValue(body)
                .retrieve()
                .bodyToMono(String.class)
                .block();

        JsonNode root = mapper.readTree(response);

        String json = root
                .path("candidates")
                .get(0)
                .path("content")
                .path("parts")
                .get(0)
                .path("text")
                .asText();
        System.out.println(json);
        json = json.replace("```json", "")
                   .replace("```", "")
                   .trim();

        return mapper.readValue(json, AnalysisResponse.class);
    }
}