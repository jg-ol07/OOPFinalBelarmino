package br.com.flexolx.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.stream.Collectors;

/**
 * Traduz as excecoes lancadas pelo modelo de dominio (IllegalArgumentException,
 * IllegalStateException, SecurityException) em respostas HTTP com status e
 * corpo JSON adequados, para que o front-end nao precise lidar com stack traces.
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    // Dados de entrada invalidos (ex: preco negativo, e-mail mal formatado).
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ErroResponseDTO> tratarIllegalArgument(IllegalArgumentException ex) {
        return ResponseEntity.badRequest()
                .body(ErroResponseDTO.of(400, "Requisicao invalida", ex.getMessage()));
    }

    // Violacao de regra de negocio / transicao de estado invalida
    // (ex: publicar anuncio que ja esta ativo).
    @ExceptionHandler(IllegalStateException.class)
    public ResponseEntity<ErroResponseDTO> tratarIllegalState(IllegalStateException ex) {
        return ResponseEntity.status(HttpStatus.CONFLICT)
                .body(ErroResponseDTO.of(409, "Conflito de estado", ex.getMessage()));
    }

    // Usuario sem permissao para executar a acao (ex: nao e o dono do anuncio).
    @ExceptionHandler(SecurityException.class)
    public ResponseEntity<ErroResponseDTO> tratarSecurity(SecurityException ex) {
        return ResponseEntity.status(HttpStatus.FORBIDDEN)
                .body(ErroResponseDTO.of(403, "Acesso negado", ex.getMessage()));
    }

    // Erros de validacao das anotacoes @Valid nos DTOs de entrada.
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErroResponseDTO> tratarValidacaoDTO(MethodArgumentNotValidException ex) {
        String mensagem = ex.getBindingResult().getFieldErrors().stream()
                .map(erro -> erro.getField() + ": " + erro.getDefaultMessage())
                .collect(Collectors.joining("; "));
        return ResponseEntity.badRequest()
                .body(ErroResponseDTO.of(400, "Requisicao invalida", mensagem));
    }
    // Id informado (usuario, imovel, proposta) nao encontrado no repositorio.
    @ExceptionHandler(RecursoNaoEncontradoException.class)
    public ResponseEntity<ErroResponseDTO> tratarNaoEncontrado(RecursoNaoEncontradoException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(ErroResponseDTO.of(404, "Recurso nao encontrado", ex.getMessage()));
    }
}
