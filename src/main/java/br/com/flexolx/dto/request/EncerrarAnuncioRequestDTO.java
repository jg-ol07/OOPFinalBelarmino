package br.com.flexolx.dto.request;

import jakarta.validation.constraints.NotBlank;

public record EncerrarAnuncioRequestDTO(
        @NotBlank String solicitanteId,
        @NotBlank String motivo
) {}
