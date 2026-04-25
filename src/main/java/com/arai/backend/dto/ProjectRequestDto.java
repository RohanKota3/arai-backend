package com.arai.backend.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class ProjectRequestDto {
    @NotBlank(message = "Prompt cannot be blank")
    private String prompt;
    
    private String projectName;
}
