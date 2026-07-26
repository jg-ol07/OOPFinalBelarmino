package br.com.flexolx.dto.request;

import jakarta.validation.constraints.NotBlank;

public record RecusaPropostaRequestDTO(
        @NotBlank String vendedorId,
        @NotBlank String motivo
) {}
