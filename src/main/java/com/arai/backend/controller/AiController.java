package com.arai.backend.controller;

import com.arai.backend.dto.AiRequestDto;
import com.arai.backend.dto.AiResponseDto;
import com.arai.backend.service.AiRouterService;
import com.arai.backend.service.HistoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/ai")
@RequiredArgsConstructor
public class AiController {

    private final AiRouterService aiRouterService;
    private final HistoryService historyService;

    @PostMapping("/generate")
    public Mono<ResponseEntity<AiResponseDto>> generateCode(@Valid @RequestBody AiRequestDto request) {
        String userId = (String) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        
        return aiRouterService.processRequest(request)
                .map(response -> {
                    historyService.saveInteraction(userId, request.getPrompt(), response.getResponse(), response.getModelUsed());
                    return ResponseEntity.ok(response);
                });
    }

    @PostMapping("/debug")
    public Mono<ResponseEntity<AiResponseDto>> debugCode(@Valid @RequestBody AiRequestDto request) {
        String userId = (String) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        // Here we could prefix the prompt to focus on debugging
        AiRequestDto debugRequest = new AiRequestDto();
        debugRequest.setModel(request.getModel());
        debugRequest.setPrompt("Please debug the following code or issue: \n" + request.getPrompt());

        return aiRouterService.processRequest(debugRequest)
                .map(response -> {
                    historyService.saveInteraction(userId, request.getPrompt(), response.getResponse(), response.getModelUsed());
                    return ResponseEntity.ok(response);
                });
    }
}
