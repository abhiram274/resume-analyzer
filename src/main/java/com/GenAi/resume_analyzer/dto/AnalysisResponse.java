package com.GenAi.resume_analyzer.dto;

import lombok.Data;
import java.util.List;

@Data
public class AnalysisResponse {

    private List<String> skillsFound;

    private List<String> missingSkills;

    private List<String> suggestions;
}