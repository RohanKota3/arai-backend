package com.arai.backend.service;

import com.arai.backend.entity.History;
import com.arai.backend.repository.HistoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class HistoryService {

    private final HistoryRepository historyRepository;

    public void saveInteraction(String userId, String prompt, String response, String modelUsed) {
        History history = History.builder()
                .userId(userId)
                .prompt(prompt)
                .response(response)
                .modelUsed(modelUsed)
                .timestamp(LocalDateTime.now())
                .build();
        historyRepository.save(history);
    }
    
    public List<History> getUserHistory(String userId) {
        return historyRepository.findByUserIdOrderByTimestampDesc(userId);
    }
}
