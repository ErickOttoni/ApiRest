package com.baozi.store.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

/**
 * Tratador Global de Exceções — captura erros de validação em toda a aplicação.
 *
 * @RestControllerAdvice → intercepta exceções lançadas em qualquer Controller
 *                         e retorna respostas HTTP tratadas em vez de um stack trace.
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    /**
     * Captura erros de validação (@Valid falhou).
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> tratarErrosDeValidacao(
            MethodArgumentNotValidException ex) {

        Map<String, String> erros = new HashMap<>();

        // Itera sobre todos os erros de campo coletados pelo Bean Validation
        for (FieldError erro : ex.getBindingResult().getFieldErrors()) {
            erros.put(erro.getField(), erro.getDefaultMessage());
        }

        // Retorna 400 Bad Request com o mapa de erros
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(erros);
    }
}
