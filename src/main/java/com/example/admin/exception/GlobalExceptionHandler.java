package com.example.admin.exception;

import feign.FeignException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(FeignException.class)
    public ResponseEntity<Map<String, Object>> handleFeignException(FeignException ex) {
        System.err.println("❌ Error llamando a microservicio: " + ex.getMessage());
        
        Map<String, Object> error = new HashMap<>();
        error.put("success", false);
        error.put("message", "Error al comunicarse con el microservicio");
        error.put("status", ex.status());
        
        return ResponseEntity.status(ex.status()).body(error);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, Object>> handleGenericException(Exception ex) {
        System.err.println("❌ Error: " + ex.getMessage());
        ex.printStackTrace();
        
        Map<String, Object> error = new HashMap<>();
        error.put("success", false);
        error.put("message", "Error interno del servidor");
        error.put("details", ex.getMessage());
        
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
    }
}
