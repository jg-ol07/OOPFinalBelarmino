package br.com.flexolx.dto.response;

import br.com.flexolx.model.imovel.Apartamento;
import br.com.flexolx.model.imovel.Casa;
import br.com.flexolx.model.imovel.Imovel;
import br.com.flexolx.model.imovel.Kitnet;
import br.com.flexolx.model.imovel.Terreno;

import java.math.BigDecimal;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Representacao unificada de qualquer subtipo de {@link Imovel} para a API.
 * O campo {@code detalhes} carrega os atributos especificos de cada subtipo
 * (Casa, Apartamento, Kitnet ou Terreno), permitindo que o front-end use uma
 * unica interface para listar imoveis de tipos diferentes.
 */
public record ImovelResponseDTO(
        String id,
        String titulo,
        String descricao,
        BigDecimal preco,
        String vendedorId,
        String vendedorNome,
        double areaTotal,
        int quantidadeQuartos,
        String endereco,
        String tipoImovel,
        String status,
        String statusAvaliacao,
        String statusConservacao,
        Map<String, Object> detalhes
) {
    public static ImovelResponseDTO from(Imovel imovel) {
        return new ImovelResponseDTO(
                imovel.getId().toString(),
                imovel.getTitulo(),
                imovel.getDescricao(),
                imovel.getPreco(),
                imovel.getVendedor().getId(),
                imovel.getVendedor().getNome(),
                imovel.getAreaTotal(),
                imovel.getQuantidadeQuartos(),
                imovel.getEndereco(),
                imovel.getTipoImovel().name(),
                imovel.getStatus().name(),
                imovel.getStatusAvaliacao().name(),
                imovel.getStatusConservacao().name(),
                extrairDetalhes(imovel)
        );
    }

    private static Map<String, Object> extrairDetalhes(Imovel imovel) {
        Map<String, Object> detalhes = new LinkedHashMap<>();

        if (imovel instanceof Casa casa) {
            detalhes.put("quantidadeBanheiros", casa.getQuantidadeBanheiros());
            detalhes.put("vagasGaragem", casa.getVagasGaragem());
            detalhes.put("possuiQuintal", casa.isPossuiQuintal());
        } else if (imovel instanceof Apartamento apto) {
            detalhes.put("andar", apto.getAndar());
            detalhes.put("quantidadeBanheiros", apto.getQuantidadeBanheiros());
            detalhes.put("vagasGaragem", apto.getVagasGaragem());
            detalhes.put("possuiElevador", apto.isPossuiElevador());
            detalhes.put("valorCondominio", apto.getValorCondominio());
        } else if (imovel instanceof Kitnet kitnet) {
            detalhes.put("quantidadeBanheiros", kitnet.getQuantidadeBanheiros());
            detalhes.put("mobiliada", kitnet.isMobiliada());
        } else if (imovel instanceof Terreno terreno) {
            detalhes.put("largura", terreno.getLargura());
            detalhes.put("comprimento", terreno.getComprimento());
            detalhes.put("plano", terreno.isPlano());
        }

        return detalhes;
    }
}
