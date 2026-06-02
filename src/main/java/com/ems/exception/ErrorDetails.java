package com.ems.exception;

import lombok.*;

import java.time.LocalDateTime;
import java.util.Map;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ErrorDetails {

    private int statusCode;
    private String message;
    private String path;
    private LocalDateTime timestamp;

    // Only populated for validation errors
    private Map<String, String> fieldErrors;
}
