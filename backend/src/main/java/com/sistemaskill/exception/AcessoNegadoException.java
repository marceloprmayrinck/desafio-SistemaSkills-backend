package com.sistemaskill.exception;

import org.springframework.http.HttpStatus;

// Usada quando o usuário autenticado tenta acessar/alterar dados de
// OUTRO usuário (ex: usuarioId da URL diferente do usuarioId do token).
public class AcessoNegadoException extends ApiException {
    public AcessoNegadoException() {
        super("Você não tem permissão para acessar este recurso", HttpStatus.FORBIDDEN);
    }
}
