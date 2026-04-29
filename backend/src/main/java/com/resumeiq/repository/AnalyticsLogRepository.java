package com.resumeiq.repository;

import com.resumeiq.entity.AnalyticsLog;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.data.mongodb.repository.Aggregation;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface AnalyticsLogRepository extends MongoRepository<AnalyticsLog, String> {
    Page<AnalyticsLog> findByOrderByCreatedAtDesc(Pageable pageable);

    @Aggregation(pipeline = {
        "{ $match: { 'createdAt': { $gte: ?0 } } }",
        "{ $group: { _id: '$event', count: { $sum: 1 } } }",
        "{ $sort: { count: -1 } }"
    })
    List<java.util.Map<String, Object>> countEventsSince(LocalDateTime since);
}
