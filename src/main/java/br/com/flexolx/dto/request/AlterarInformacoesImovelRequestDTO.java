package br.com.flexolx.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

import java.math.BigDecimal;

/** Usado para editar titulo/descricao/preco/area/quartos/endereco de qualquer tipo de imovel. */
public record AlterarInformacoesImovelRequestDTO(
        @NotBlank String solicitanteId,
        @NotBlank String titulo,
        @NotBlank String descricao,
        @NotNull @Positive BigDecimal preco,
        @Positive double areaTotal,
        @PositiveOrZero int quantidadeQuartos,
        @NotBlank String endereco
) {}
