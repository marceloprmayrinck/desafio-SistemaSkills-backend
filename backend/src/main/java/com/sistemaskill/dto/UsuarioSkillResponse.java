package com.sistemaskill.dto;

public record UsuarioSkillResponse(
        Long id,
        Long skillId,
        String nome,
        String descricao,
        String imagemUrl,
        String level
) {
}
