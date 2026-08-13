package com.sistemaskill.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record AssociarSkillRequest(
        @NotNull(message = "skillId é obrigatório") Long skillId,
        @NotBlank(message = "Level é obrigatório") String level
) {
}
