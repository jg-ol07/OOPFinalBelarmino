package br.com.flexolx.repository;

import br.com.flexolx.model.enums.StatusAnuncio;
import br.com.flexolx.model.enums.TipoImovel;
import br.com.flexolx.model.imovel.Imovel;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * Contrato de persistencia para imoveis.
 * <p>
 * A implementacao atual guarda os dados em memoria. Trocar para um banco
 * relacional no futuro exige apenas uma nova implementacao desta interface
 * (por exemplo, um adapter que converte {@link Imovel} para uma entidade JPA),
 * sem alterar service nem controller.
 * </p>
 */
public interface ImovelRepository {

    Imovel salvar(Imovel imovel);

    Optional<Imovel> buscarPorId(UUID id);

    List<Imovel> listarTodos();

    List<Imovel> listarPorTipo(TipoImovel tipo);

    List<Imovel> listarPorStatus(StatusAnuncio status);

    List<Imovel> listarPorVendedor(String vendedorId);
}
