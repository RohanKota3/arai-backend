package com.arai.backend.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class AiRequestDto {
    @NotBlank(message = "Prompt cannot be blank")
    private String prompt;
    
    @NotBlank(message = "Model mode is required (e.g., openai, gemini, claude, deepseek, smart)")
    private String model;
}
