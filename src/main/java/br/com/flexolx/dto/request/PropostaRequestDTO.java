package br.com.flexolx.dto.request;

import br.com.flexolx.model.enums.FormaPagamento;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record PropostaRequestDTO(
        @NotBlank String imovelId,
        @NotBlank String proponenteId,
        @NotNull @Positive BigDecimal valorOfertado,
        @NotNull FormaPagamento formaPagamento,
        String mensagem,
        @NotNull @Future LocalDateTime validadeEm
) {}
