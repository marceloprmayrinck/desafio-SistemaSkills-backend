package com.sistemaskill.dto;

public record LoginResponse(
        String token,
        Long usuarioId,
        String login,
        String nomeUsuario
) {
}
