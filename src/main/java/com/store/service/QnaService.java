package com.store.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

@Service
public class QnaService {
    
    @Value("${gemini.api.url}")
    private String geminiApiUrl;

    @Value("${gemini.api.key}")
    private String geminiApiKey;

    private final WebClient webClient;

    // Simple in-memory store for demo (replace with DB/session in prod)
    private final Map<String, List<Map<String, Object>>> conversationHistory = new ConcurrentHashMap<>();

    public QnaService(WebClient.Builder webClient) {
        this.webClient = webClient.build();
    }

    public String getAnswer(String sessionId, String question) {
    	 List<Map<String, Object>> history = conversationHistory.getOrDefault(sessionId, new ArrayList<>());

    	    // Add user message
    	    history.add(Map.of(
    	        "role", "user",
    	        "parts", new Object[]
    	        		{Map.of("text", question)}
    	    ));

    	    Map<String, Object> requestBody = Map.of(
    	        "contents", history.toArray()
    	    );

    	    try {
    	        String response = webClient.post()
    	            .uri(geminiApiUrl + "?key=" + geminiApiKey)
    	            .header("Content-Type", "application/json")
    	            .bodyValue(requestBody)
    	            .retrieve()
    	            .bodyToMono(String.class)
    	            .block();

    	        ObjectMapper mapper = new ObjectMapper();
    	        JsonNode root = mapper.readTree(response);

    	        String answer = root.path("candidates")
    	                            .path(0)
    	                            .path("content")
    	                            .path("parts")
    	                            .path(0)
    	                            .path("text")
    	                            .asText();

    	        // Add assistant reply to history
    	        history.add(Map.of(
    	            "role", "assistant",
    	            "parts", new Object[]{Map.of("text", answer)}
    	        ));

    	        conversationHistory.put(sessionId, history);

    	        return answer;
    	    } catch (Exception e) {
    	        e.printStackTrace();
    	        return "Error getting answer from Gemini.";
    	    }
    	}
    
    
    public List<String> getUserQuestions(String sessionId) {
        List<Map<String, Object>> history = conversationHistory.getOrDefault(sessionId, new ArrayList<>());
        List<String> questions = new ArrayList<>();
        
        for (Map<String, Object> message : history) {
            String role = (String) message.get("role");
            if ("user".equals(role)) {
                Object[] parts = (Object[]) message.get("parts");
                if (parts.length > 0) {
                    Map<String, String> partMap = (Map<String, String>) parts[0];
                    questions.add(partMap.get("text"));
                }
            }
        }
        return questions;
    }

    

}
