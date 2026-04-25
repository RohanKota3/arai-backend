package com.arai.backend.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "histories")
public class History {
    @Id
    private String id;
    
    private String userId;
    private String prompt;
    private String response;
    private String modelUsed;
    
    private LocalDateTime timestamp;
}
