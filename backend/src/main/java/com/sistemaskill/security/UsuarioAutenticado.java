package com.sistemaskill.security;

// Representa o usuário identificado a partir do token JWT.
// É esse objeto que fica disponível no SecurityContext durante a
// requisição (veja JwtAuthenticationFilter), e os controllers podem
// recuperá-lo para saber "quem" está fazendo a chamada.
public record UsuarioAutenticado(Long id, String login) {
}
