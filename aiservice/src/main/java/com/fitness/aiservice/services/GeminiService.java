package com.fitness.aiservice.services;

import com.fitness.aiservice.dto.AiAnalysisResponse;
import com.fitness.aiservice.model.Activity;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

import java.util.stream.Collectors;

@Service
public class GeminiService {

    private final ChatClient chatClient;

    public GeminiService(ChatClient.Builder builder){
        this.chatClient = builder.build();
    }

    public AiAnalysisResponse analyzeActivity(Activity activity) {
        // Convert the map to a readable string for the AI
        String metricsString = activity.getAdditionalMetrics().entrySet().stream()
                .map(e -> e.getKey() + ": " + e.getValue())
                .collect(Collectors.joining(", "));

        return chatClient.prompt()
                .user(u -> u.text("""
                Analyze this fitness activity and provide detailed recommendations in the EXACT JSON format requested.
                
                Analyze this activity:
                Activity Type: {type}
                Duration: {duration} minutes
                Calories Burned: {calories}
                Additional Metrics: {metrics}
                
                Provide detailed analysis focusing on performance, improvements, next workout suggestions, and safety guidelines.
                """)
                        .param("type", activity.getType())
                        .param("duration", activity.getDuration())
                        .param("calories", activity.getCaloriesBurned())
                        .param("metrics", metricsString))
                .call()
                .entity(AiAnalysisResponse.class);
    }
}
