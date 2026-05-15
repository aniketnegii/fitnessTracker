package com.fitness.aiservice.services;

import com.fitness.aiservice.model.Recommendation;
import com.fitness.aiservice.repositories.RecommendationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RecommendationService {

    private final RecommendationRepository recommendationRepository;

    public List<Recommendation> getUserRecommendations(String userId) {
        List<Recommendation> listOfUserRecommendation = recommendationRepository.findAllByUserId(userId);
        return listOfUserRecommendation;
    }

    public Recommendation getActivityRecommendations(String activityId) {
        Recommendation recommendation = recommendationRepository.findByActivityId(activityId)
                .orElseThrow( () -> new RuntimeException("No valid activity found with " + activityId));
        return recommendation;
    }
}
