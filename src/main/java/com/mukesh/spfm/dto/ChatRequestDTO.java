package com.mukesh.spfm.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;
import java.util.Map;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ChatRequestDTO {

    @NotBlank(message = "Message cannot be empty")
    private String message;

    // Conversation history for context (last few messages)
    // Each message is a Map with "role" and "content" keys
    private List<Map<String, String>> conversationHistory;
}
