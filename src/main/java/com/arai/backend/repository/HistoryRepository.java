package com.arai.backend.repository;

import com.arai.backend.entity.History;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface HistoryRepository extends MongoRepository<History, String> {
    List<History> findByUserIdOrderByTimestampDesc(String userId);
}
