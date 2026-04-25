package com.arai.backend.service;

import com.arai.backend.dto.AiRequestDto;
import com.arai.backend.dto.AiResponseDto;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.Map;

@Slf4j
@Service
@RequiredArgsConstructor
public class AiRouterService {

    private final WebClient.Builder webClientBuilder;
    
    @Value("${arai.ai.openai.api-key:}")
    private String openAiKey;
    
    @Value("${arai.ai.gemini.api-key:}")
    private String geminiKey;
    
    @Value("${arai.ai.claude.api-key:}")
    private String claudeKey;

    @Value("${arai.ai.deepseek.api-key:}")
    private String deepseekKey;

    public Mono<AiResponseDto> processRequest(AiRequestDto request) {
        String modelMode = request.getModel().toLowerCase();
        
        if ("smart".equals(modelMode)) {
            return routeSmartMode(request.getPrompt());
        }
        
        return executeModel(modelMode, request.getPrompt());
    }

    private Mono<AiResponseDto> routeSmartMode(String prompt) {
        // Simple heuristic based routing for "Smart" mode
        String selectedModel = "openai";
        
        if (prompt.toLowerCase().contains("debug") || prompt.toLowerCase().contains("error")) {
            selectedModel = "claude"; // Claude might be better at long debugging
        } else if (prompt.toLowerCase().contains("generate") && prompt.toLowerCase().contains("project")) {
            selectedModel = "gemini"; // Gemini might be faster for large generation
        } else if (prompt.toLowerCase().contains("optimize") || prompt.toLowerCase().contains("algorithm")) {
            selectedModel = "deepseek"; // Deepseek might be better at complex algorithms
        }
        
        log.info("Smart Router selected: {} for prompt", selectedModel);
        return executeModel(selectedModel, prompt);
    }

    private Mono<AiResponseDto> executeModel(String model, String prompt) {
        return switch (model) {
            case "openai" -> callOpenAi(prompt);
            case "gemini" -> callGemini(prompt);
            case "claude" -> callClaude(prompt);
            case "deepseek" -> callDeepseek(prompt);
            default -> Mono.just(AiResponseDto.builder()
                    .response("Error: Unsupported model selected.")
                    .modelUsed("none")
                    .build());
        };
    }

    // --- Mock Implementations of Actual API Calls --- 
    // In a full production scenario, these would hit the exact REST endpoints of the providers.
    
    private Mono<AiResponseDto> callOpenAi(String prompt) {
        log.info("Calling OpenAI...");
        // Example logic
        return Mono.just(AiResponseDto.builder()
                .response("Response from OpenAI GPT-4: [Simulated] Analyzed your prompt: " + prompt)
                .modelUsed("openai")
                .build());
    }

    private Mono<AiResponseDto> callGemini(String prompt) {
        log.info("Calling Gemini...");
        return Mono.just(AiResponseDto.builder()
                .response("Response from Google Gemini: [Simulated] Generated code for: " + prompt)
                .modelUsed("gemini")
                .build());
    }

    private Mono<AiResponseDto> callClaude(String prompt) {
        log.info("Calling Claude...");
        return Mono.just(AiResponseDto.builder()
                .response("Response from Anthropic Claude: [Simulated] Debugged the issue for: " + prompt)
                .modelUsed("claude")
                .build());
    }
    
    private Mono<AiResponseDto> callDeepseek(String prompt) {
        log.info("Calling Deepseek...");
        return Mono.just(AiResponseDto.builder()
                .response("Response from DeepSeek: [Simulated] Optimized algorithm for: " + prompt)
                .modelUsed("deepseek")
                .build());
    }
}
