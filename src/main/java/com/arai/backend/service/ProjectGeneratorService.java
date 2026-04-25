package com.arai.backend.service;

import com.arai.backend.dto.AiRequestDto;
import com.arai.backend.entity.Project;
import com.arai.backend.repository.ProjectRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class ProjectGeneratorService {

    private final ProjectRepository projectRepository;
    private final AiRouterService aiRouterService;

    public Project generateProject(String userId, String projectName, String prompt) {
        String architecturePrompt = "Generate a standard web architecture for a project named '" + projectName + "' with the following requirements: " + prompt + ". Return as JSON describing the folder structure and tech stack.";
        
        AiRequestDto req = new AiRequestDto();
        req.setPrompt(architecturePrompt);
        req.setModel("smart");

        String generatedArchitectureJson = aiRouterService.processRequest(req).block().getResponse();
        
        Project project = Project.builder()
                .userId(userId)
                .projectName(projectName)
                .prompt(prompt)
                .architectureJson(generatedArchitectureJson)
                .generatedAt(LocalDateTime.now())
                .build();
                
        return projectRepository.save(project);
    }
}
