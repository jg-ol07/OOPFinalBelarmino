package br.com.flexolx.repository;

import br.com.flexolx.model.proposta.Proposta;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

@Repository
public class InMemoryPropostaRepository implements PropostaRepository {

    private final Map<UUID, Proposta> dados = new ConcurrentHashMap<>();

    @Override
    public Proposta salvar(Proposta proposta) {
        dados.put(proposta.getId(), proposta);
        return proposta;
    }

    @Override
    public Optional<Proposta> buscarPorId(UUID id) {
        return Optional.ofNullable(dados.get(id));
    }

    @Override
    public List<Proposta> listarTodas() {
        return List.copyOf(dados.values());
    }

    @Override
    public List<Proposta> listarPorImovel(UUID imovelId) {
        return dados.values().stream()
                .filter(p -> p.getImovel().getId().equals(imovelId))
                .collect(Collectors.toList());
    }

    @Override
    public List<Proposta> listarPorProponente(String proponenteId) {
        return dados.values().stream()
                .filter(p -> p.getProponente().getId().equals(proponenteId))
                .collect(Collectors.toList());
    }
}
