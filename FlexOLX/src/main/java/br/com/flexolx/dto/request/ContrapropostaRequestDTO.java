package br.com.flexolx.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public record ContrapropostaRequestDTO(
        @NotBlank String vendedorId,
        @NotNull @Positive BigDecimal novoValor
) {}
