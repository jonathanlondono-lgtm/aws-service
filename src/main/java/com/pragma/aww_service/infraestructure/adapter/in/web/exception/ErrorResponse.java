package com.pragma.aww_service.infraestructure.adapter.in.web.exception;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.Map;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ErrorResponse {
    private LocalDateTime timestamp;
    private int status;
    private String code; // Código de error de negocio, p.ej. INVALID_INPUT, NOT_FOUND, DUPLICATE_RESOURCE
    private String error;
    private String message;
    private String path; // endpoint
    private String traceId; // id de correlación
    private Map<String, String> validationErrors;
}
