package com.resumeiq.repository;

import com.resumeiq.entity.AtsScore;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.data.mongodb.repository.Aggregation;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface AtsScoreRepository extends MongoRepository<AtsScore, String> {
    Page<AtsScore> findByUserId(String userId, Pageable pageable);
    Optional<AtsScore> findTopByUserIdOrderByCreatedAtDesc(String userId);
    List<AtsScore> findTop10ByUserIdOrderByCreatedAtDesc(String userId);

    @Aggregation(pipeline = { "{ $group: { _id: null, avgScore: { $avg: '$overallScore' } } }" })
    Double findAverageScore();

    @Aggregation(pipeline = { 
        "{ $match: { 'user.$id': ?0 } }", 
        "{ $group: { _id: null, avgScore: { $avg: '$overallScore' } } }" 
    })
    Double findAverageScoreByUserId(String userId);

    @Query(value = "{ 'createdAt': { $gte: ?0 } }", count = true)
    long countScansAfter(LocalDateTime since);

    @Aggregation(pipeline = {
        "{ $group: { _id: '$jobRole.$id', name: { $first: '$jobRole.name' }, count: { $sum: 1 } } }",
        "{ $sort: { count: -1 } }",
        "{ $limit: 10 }"
    })
    List<java.util.Map<String, Object>> findTopJobRoles();

    List<AtsScore> findByUserIdOrderByCreatedAtDesc(String userId, Pageable pageable);
}
