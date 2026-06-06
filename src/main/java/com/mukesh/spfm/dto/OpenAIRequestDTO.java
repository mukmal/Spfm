package com.mukesh.spfm.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OpenAIRequestDTO {

    private String model;
    private List<OpenAIMessage> messages;
    private double temperature;
    @JsonProperty("max_tokens")
    private int maxTokens;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class OpenAIMessage {
        private String role; // "user" or "assistant"
        private String content;
    }
}
