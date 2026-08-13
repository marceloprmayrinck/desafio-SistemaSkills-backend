package com.sistemaskill.exception;

import org.springframework.http.HttpStatus;

// Exceção base de negócio. Cada subclasse já sabe qual status HTTP
// deve retornar, então o GlobalExceptionHandler não precisa adivinhar.
public class ApiException extends RuntimeException {

    private final HttpStatus status;

    public ApiException(String mensagem, HttpStatus status) {
        super(mensagem);
        this.status = status;
    }

    public HttpStatus getStatus() {
        return status;
    }
}
