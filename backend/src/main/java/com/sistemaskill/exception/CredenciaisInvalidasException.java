package com.sistemaskill.exception;

import org.springframework.http.HttpStatus;

public class CredenciaisInvalidasException extends ApiException {
    public CredenciaisInvalidasException() {
        super("Login ou senha inválidos", HttpStatus.UNAUTHORIZED);
    }
}
