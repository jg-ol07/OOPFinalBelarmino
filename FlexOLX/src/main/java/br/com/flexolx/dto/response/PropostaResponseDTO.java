package br.com.flexolx.dto.response;

import br.com.flexolx.model.proposta.Proposta;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record PropostaResponseDTO(
        String id,
        String imovelId,
        String imovelTitulo,
        String proponenteId,
        String proponenteNome,
        BigDecimal valorOfertado,
        BigDecimal valorContraproposta,
        BigDecimal valorAcordado,
        String formaPagamento,
        String mensagem,
        String status,
        String motivoRecusa,
        LocalDateTime criadaEm,
        LocalDateTime validadeEm,
        LocalDateTime respondidaEm,
        LocalDateTime concluidaEm
) {
    public static PropostaResponseDTO from(Proposta proposta) {
        return new PropostaResponseDTO(
                proposta.getId().toString(),
                proposta.getImovel().getId().toString(),
                proposta.getImovel().getTitulo(),
                proposta.getProponente().getId(),
                proposta.getProponente().getNome(),
                proposta.getValorOfertado(),
                proposta.getValorContraproposta(),
                proposta.getValorAcordado(),
                proposta.getFormaPagamento().name(),
                proposta.getMensagem(),
                proposta.getStatus().name(),
                proposta.getMotivoRecusa(),
                proposta.getCriadaEm(),
                proposta.getValidadeEm(),
                proposta.getRespondidaEm(),
                proposta.getConcluidaEm()
        );
    }
}
