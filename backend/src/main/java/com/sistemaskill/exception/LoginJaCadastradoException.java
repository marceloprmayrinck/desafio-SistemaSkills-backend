package com.sistemaskill.exception;

import org.springframework.http.HttpStatus;

public class LoginJaCadastradoException extends ApiException {
    public LoginJaCadastradoException() {
        super("Login já cadastrado", HttpStatus.CONFLICT);
    }
}
