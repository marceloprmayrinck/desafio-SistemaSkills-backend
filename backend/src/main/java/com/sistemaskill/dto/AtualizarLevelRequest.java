package com.sistemaskill.dto;

import jakarta.validation.constraints.NotBlank;

public record AtualizarLevelRequest(
        @NotBlank(message = "Level é obrigatório") String level
) {
}
