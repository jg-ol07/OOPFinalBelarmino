package br.com.flexolx.exception;

/** Lancada quando um id informado (usuario, imovel, proposta) nao existe no repositorio. */
public class RecursoNaoEncontradoException extends RuntimeException {
    public RecursoNaoEncontradoException(String mensagem) {
        super(mensagem);
    }
}
