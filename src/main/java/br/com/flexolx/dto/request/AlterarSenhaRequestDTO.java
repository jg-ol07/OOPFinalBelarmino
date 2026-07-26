package br.com.flexolx.dto.request;

import jakarta.validation.constraints.NotBlank;

public record AlterarSenhaRequestDTO(
        @NotBlank String senhaAntiga,
        @NotBlank String novaSenha
) {}
