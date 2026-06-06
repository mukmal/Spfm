package com.mukesh.spfm.controller;

import com.mukesh.spfm.common.ApiResponse;
import com.mukesh.spfm.dto.ChatRequestDTO;
import com.mukesh.spfm.dto.ChatResponseDTO;
import com.mukesh.spfm.service.ChatbotService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/chatbot")
@RequiredArgsConstructor
@Slf4j
public class ChatbotController {

    private final ChatbotService chatbotService;

    @PostMapping("/ask")
    public ApiResponse<ChatResponseDTO> askChatbot(
            @Valid @RequestBody ChatRequestDTO request,
            Authentication authentication) {

        try {
            if (authentication == null || !authentication.isAuthenticated()) {
                return ApiResponse.<ChatResponseDTO>builder()
                        .success(false)
                        .message("User not authenticated")
                        .timestamp(LocalDateTime.now())
                        .build();
            }

            ChatResponseDTO response = chatbotService.processMessage(
                    request,
                    authentication,
                    request.getConversationHistory()
            );

            return ApiResponse.<ChatResponseDTO>builder()
                    .success(true)
                    .message("Chatbot response generated successfully")
                    .data(response)
                    .timestamp(LocalDateTime.now())
                    .build();

        } catch (Exception e) {
            log.error("Error in chatbot request", e);
            return ApiResponse.<ChatResponseDTO>builder()
                    .success(false)
                    .message("Error processing your request: " + e.getMessage())
                    .timestamp(LocalDateTime.now())
                    .build();
        }
    }
}
