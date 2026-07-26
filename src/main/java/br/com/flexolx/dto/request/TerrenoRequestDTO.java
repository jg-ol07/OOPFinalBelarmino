package br.com.flexolx.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public record TerrenoRequestDTO(
        @NotBlank String titulo,
        @NotBlank String descricao,
        @NotNull @Positive BigDecimal preco,
        @NotBlank String vendedorId,
        @NotBlank String endereco,
        @Positive double largura,
        @Positive double comprimento,
        boolean plano
) {}
