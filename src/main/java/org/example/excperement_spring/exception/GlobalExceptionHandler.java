package org.example.excperement_spring.exception;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@ControllerAdvice
@RestControllerAdvice
public class GlobalExceptionHandler {

    private Map<String, String> createErrorMap(Exception ex) {
        Map<String, String> error = new HashMap<>();
            error.put("error", ex.getClass().getSimpleName());
            error.put("message", ex.getMessage());
        return error;
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String,String>> handleMethodArgumentNotValidException(MethodArgumentNotValidException ex) {
        return ResponseEntity.badRequest().body(createErrorMap(ex));
    }

    @ExceptionHandler(AuthorNotFound.class)
    public ResponseEntity<Map<String,String>> handleAuthorNotFound(AuthorNotFound ex) {
        return ResponseEntity.badRequest().body(createErrorMap(ex));
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<Map<String,String>> handleDataIntegrityViolationException(DataIntegrityViolationException ex) {
        return ResponseEntity.badRequest().body(createErrorMap(ex));
    }
}
