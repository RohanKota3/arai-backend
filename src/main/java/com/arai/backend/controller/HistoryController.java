package com.arai.backend.controller;

import com.arai.backend.entity.History;
import com.arai.backend.service.HistoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/history")
@RequiredArgsConstructor
public class HistoryController {

    private final HistoryService historyService;

    @GetMapping
    public ResponseEntity<List<History>> getUserHistory() {
        String userId = (String) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        List<History> historyList = historyService.getUserHistory(userId);
        return ResponseEntity.ok(historyList);
    }
}
