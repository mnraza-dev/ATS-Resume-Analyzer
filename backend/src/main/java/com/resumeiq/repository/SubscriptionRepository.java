package com.resumeiq.repository;

import com.resumeiq.entity.Subscription;
import com.resumeiq.enums.SubscriptionPlan;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Aggregation;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface SubscriptionRepository extends MongoRepository<Subscription, String> {
    Optional<Subscription> findByUserId(String userId);

    @Aggregation(pipeline = {
        "{ $group: { _id: '$plan', count: { $sum: 1 } } }"
    })
    List<Object> countByPlanGrouped();

    long countByPlan(SubscriptionPlan plan);
}
