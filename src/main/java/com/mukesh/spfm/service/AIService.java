package com.mukesh.spfm.service;

import com.mukesh.spfm.dto.GeminiRequestDTO;
import com.mukesh.spfm.dto.GeminiResponseDTO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
@Slf4j
@RequiredArgsConstructor
public class AIService {

    private final RestTemplate restTemplate;

    @Value("${gemini.api.key:}")
    private String geminiApiKey;

    @Value("${gemini.api.url:https://generativelanguage.googleapis.com/v1beta/models/gemini-2.5-flash:generateContent}")
    private String geminiApiUrl;

    private static final String SYSTEM_PROMPT = "You are a helpful and friendly finance assistant. Provide concise, clear, and practical responses. Keep responses under 150 words.";

    /**
     * Send a message to Google Gemini and get a response (FREE API)
     * @param message The user's message
     * @param conversationHistory List of previous messages for context
     * @return AI response text
     */
    public String getAIResponse(String message, List<Map<String, String>> conversationHistory) {
        try {
            if (geminiApiKey == null || geminiApiKey.isEmpty()) {
                log.warn("Gemini API key not configured");
                return "I'm not connected to AI right now. Please ask me about your finances instead!";
            }

            // Build request for Gemini API
            GeminiRequestDTO request = new GeminiRequestDTO();
            List<GeminiRequestDTO.Content> contents = new ArrayList<>();

            // Add conversation history (last 5 messages)
            if (conversationHistory != null && !conversationHistory.isEmpty()) {
                int startIndex = Math.max(0, conversationHistory.size() - 5);
                for (int i = startIndex; i < conversationHistory.size(); i++) {
                    Map<String, String> msg = conversationHistory.get(i);
                    GeminiRequestDTO.Content content = new GeminiRequestDTO.Content();
                    // Convert role to valid Gemini values: "user" or "model"
                    String role = msg.get("role");
                    if (role == null || role.isEmpty()) {
                        role = "user";
                    } else if (!role.equals("user") && !role.equals("model")) {
                        // Convert "assistant" to "model", or any non-user role to "model"
                        role = "model";
                    }
                    content.setRole(role);
                    List<GeminiRequestDTO.Part> parts = new ArrayList<>();
                    GeminiRequestDTO.Part part = new GeminiRequestDTO.Part();
                    part.setText(msg.get("content"));
                    parts.add(part);
                    content.setParts(parts);
                    contents.add(content);
                }
            }

            // Add current message
            GeminiRequestDTO.Content userContent = new GeminiRequestDTO.Content();
            userContent.setRole("user");
            List<GeminiRequestDTO.Part> userParts = new ArrayList<>();
            GeminiRequestDTO.Part userPart = new GeminiRequestDTO.Part();
            userPart.setText(SYSTEM_PROMPT + "\n\nUser: " + message);
            userParts.add(userPart);
            userContent.setParts(userParts);
            contents.add(userContent);

            request.setContents(contents);

            // Add generation config
            GeminiRequestDTO.GenerationConfig config = new GeminiRequestDTO.GenerationConfig();
            config.setTemperature(0.7f);
            config.setMaxOutputTokens(500);
            request.setGenerationConfig(config);

            // Make API call with API key in URL
            String urlWithKey = geminiApiUrl + "?key=" + geminiApiKey;
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);

            HttpEntity<GeminiRequestDTO> entity = new HttpEntity<>(request, headers);

            GeminiResponseDTO response = restTemplate.postForObject(
                    urlWithKey,
                    entity,
                    GeminiResponseDTO.class
            );

            if (response != null && response.getCandidates() != null && !response.getCandidates().isEmpty()) {
                String text = response.getCandidates().get(0).getContent().getParts().get(0).getText();
                return text.trim();
            }

            return "Sorry, I couldn't get a response from AI. Please try again.";

        } catch (Exception e) {
            log.error("Error calling Gemini API: {}", e.getMessage(), e);
            return "I encountered an error connecting to AI. Let me help with your finances instead!";
        }
    }

    /**
     * Check if API is configured
     */
    public boolean isAIEnabled() {
        return geminiApiKey != null && !geminiApiKey.isEmpty();
    }
}
