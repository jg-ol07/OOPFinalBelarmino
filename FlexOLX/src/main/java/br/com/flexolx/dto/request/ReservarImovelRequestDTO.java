package br.com.flexolx.dto.request;

import jakarta.validation.constraints.NotBlank;

public record ReservarImovelRequestDTO(@NotBlank String interessadoId) {}
