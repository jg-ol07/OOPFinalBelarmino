package br.com.flexolx.repository;

import br.com.flexolx.model.enums.StatusAnuncio;
import br.com.flexolx.model.enums.TipoImovel;
import br.com.flexolx.model.imovel.Imovel;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

/**
 * Implementacao em memoria de {@link ImovelRepository}, usando um
 * {@link ConcurrentHashMap} para permitir acesso seguro em ambiente
 * multi-thread (varias requisicoes HTTP simultaneas).
 * <p>
 * Os dados sao perdidos quando a aplicacao e reiniciada.
 * </p>
 */
@Repository
public class InMemoryImovelRepository implements ImovelRepository {

    private final Map<UUID, Imovel> dados = new ConcurrentHashMap<>();

    @Override
    public Imovel salvar(Imovel imovel) {
        dados.put(imovel.getId(), imovel);
        return imovel;
    }

    @Override
    public Optional<Imovel> buscarPorId(UUID id) {
        return Optional.ofNullable(dados.get(id));
    }

    @Override
    public List<Imovel> listarTodos() {
        return List.copyOf(dados.values());
    }

    @Override
    public List<Imovel> listarPorTipo(TipoImovel tipo) {
        return dados.values().stream()
                .filter(i -> i.getTipoImovel() == tipo)
                .collect(Collectors.toList());
    }

    @Override
    public List<Imovel> listarPorStatus(StatusAnuncio status) {
        return dados.values().stream()
                .filter(i -> i.getStatus() == status)
                .collect(Collectors.toList());
    }

    @Override
    public List<Imovel> listarPorVendedor(String vendedorId) {
        return dados.values().stream()
                .filter(i -> i.getVendedor().getId().equals(vendedorId))
                .collect(Collectors.toList());
    }
}
