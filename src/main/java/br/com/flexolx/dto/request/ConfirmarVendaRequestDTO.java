package br.com.flexolx.dto.request;

import jakarta.validation.constraints.NotBlank;

public record ConfirmarVendaRequestDTO(
        @NotBlank String solicitanteId,
        @NotBlank String compradorId
) {}
