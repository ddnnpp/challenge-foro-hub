package com.aluracursos.challengeforohub.infra.exceptions;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.List;
import java.util.NoSuchElementException;

@RestControllerAdvice
public class CapturaExcepciones {

    @ExceptionHandler(NoSuchElementException.class)
    public ResponseEntity capturarError404Element() {
        return ResponseEntity.notFound().build();
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity capturarError400(MethodArgumentNotValidException excepciones) {
        List<FieldError> errores = excepciones.getFieldErrors();
        return ResponseEntity.badRequest().body(errores.stream()
                .map(e -> new erroresDTO(e.getField(), e.getDefaultMessage())).toList());
    }

    public record erroresDTO(
            String campo,
            String mensaje
    ) {

    }

}
