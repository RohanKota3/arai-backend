package com.arai.backend.controller;

import com.arai.backend.dto.ProjectRequestDto;
import com.arai.backend.entity.Project;
import com.arai.backend.service.ProjectGeneratorService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/projects")
@RequiredArgsConstructor
public class ProjectController {

    private final ProjectGeneratorService projectGeneratorService;

    @PostMapping("/generate")
    public ResponseEntity<Project> generateProject(@Valid @RequestBody ProjectRequestDto request) {
        String userId = (String) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        
        Project project = projectGeneratorService.generateProject(
                userId, 
                request.getProjectName(), 
                request.getPrompt()
        );
        
        return ResponseEntity.ok(project);
    }
}
