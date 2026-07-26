package br.com.flexolx.repository;

import br.com.flexolx.model.proposta.Proposta;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * Contrato de persistencia para propostas de compra.
 */
public interface PropostaRepository {

    Proposta salvar(Proposta proposta);

    Optional<Proposta> buscarPorId(UUID id);

    List<Proposta> listarTodas();

    List<Proposta> listarPorImovel(UUID imovelId);

    List<Proposta> listarPorProponente(String proponenteId);
}
