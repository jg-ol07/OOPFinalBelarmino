package br.com.flexolx.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

import java.math.BigDecimal;

public record ApartamentoRequestDTO(
        @NotBlank String titulo,
        @NotBlank String descricao,
        @NotNull @Positive BigDecimal preco,
        @NotBlank String vendedorId,
        @Positive double areaTotal,
        @PositiveOrZero int quantidadeQuartos,
        @NotBlank String endereco,
        @PositiveOrZero int andar,
        @PositiveOrZero int quantidadeBanheiros,
        @PositiveOrZero int vagasGaragem,
        boolean possuiElevador,
        @NotNull @PositiveOrZero BigDecimal valorCondominio
) {}
