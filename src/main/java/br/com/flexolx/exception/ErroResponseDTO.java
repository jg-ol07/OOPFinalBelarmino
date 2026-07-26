package br.com.flexolx.exception;

import java.time.Instant;

/**
 * Formato padronizado de erro devolvido pela API para o front-end.
 */
public record ErroResponseDTO(
        Instant timestamp,
        int status,
        String erro,
        String mensagem
) {
    public static ErroResponseDTO of(int status, String erro, String mensagem) {
        return new ErroResponseDTO(Instant.now(), status, erro, mensagem);
    }
}
