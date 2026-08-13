package com.sistemaskill.exception;

import org.springframework.http.HttpStatus;

public class SkillJaAssociadaException extends ApiException {
    public SkillJaAssociadaException() {
        super("Skill já associada a este usuário", HttpStatus.CONFLICT);
    }
}
