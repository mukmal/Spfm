package com.mukesh.spfm.exception;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.Map;

@Data
@Builder
public class ErrorResponse {

    private boolean success;
    private String message;
    private Map<String, String> errors; // for validation
    private LocalDateTime timestamp;
}