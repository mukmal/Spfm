package com.mukesh.spfm.common;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.Map;

@Data
@Builder
public class ErrorResponse {

    private boolean success;   //  THIS WAS MISSING
    private String message;
    private Map<String, String> errors;
    private LocalDateTime timestamp;
}