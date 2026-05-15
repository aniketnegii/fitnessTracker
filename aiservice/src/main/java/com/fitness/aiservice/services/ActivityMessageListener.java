package com.fitness.aiservice.services;

import com.fitness.aiservice.dto.AiAnalysisResponse;
import com.fitness.aiservice.model.Activity;
import com.fitness.aiservice.model.Recommendation;
import com.fitness.aiservice.repositories.RecommendationRepository;
import com.fitness.aiservice.utils.DataUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class ActivityMessageListener {

    private final GeminiService geminiService;
    private final RecommendationRepository recommendationRepository;

    @KafkaListener(topics = "${kafka.topic.name}", groupId = "activity-processor-group")
    public void processActivity(Activity activity){
        log.info("Received activity for processing: {}", activity.getUserId());
        AiAnalysisResponse aiAnalysisResponse = geminiService.analyzeActivity(activity);

        Recommendation recommendation = Recommendation.builder()
                .activityId(activity.getId())
                .userId(activity.getUserId())
                .recommendation(DataUtils.toNameValueString(aiAnalysisResponse.analysis()))
                .improvements(DataUtils.convertToColonSeparatedList(aiAnalysisResponse.improvements()))
                .suggestions(DataUtils.convertToColonSeparatedList(aiAnalysisResponse.suggestions()))
                .safety(aiAnalysisResponse.safety())
                .build();

        recommendationRepository.save(recommendation);
    }
}
