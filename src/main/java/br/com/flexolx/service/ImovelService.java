package br.com.flexolx.service;

import br.com.flexolx.dto.request.AlterarInformacoesImovelRequestDTO;
import br.com.flexolx.dto.request.ApartamentoRequestDTO;
import br.com.flexolx.dto.request.CasaRequestDTO;
import br.com.flexolx.dto.request.KitnetRequestDTO;
import br.com.flexolx.dto.request.TerrenoRequestDTO;
import br.com.flexolx.exception.RecursoNaoEncontradoException;
import br.com.flexolx.model.enums.StatusAnuncio;
import br.com.flexolx.model.enums.TipoImovel;
import br.com.flexolx.model.imovel.Apartamento;
import br.com.flexolx.model.imovel.Casa;
import br.com.flexolx.model.imovel.Imovel;
import br.com.flexolx.model.imovel.Kitnet;
import br.com.flexolx.model.imovel.Terreno;
import br.com.flexolx.model.usuario.Usuario;
import br.com.flexolx.repository.ImovelRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

/**
 * Orquestra os casos de uso de imoveis. As regras de negocio em si (quem pode
 * publicar, quando um imovel pode ser reservado, etc.) continuam vivendo nas
 * classes {@link Imovel} e suas subclasses -- este service so busca as
 * entidades envolvidas e delega para os metodos do dominio.
 */
@Service
public class ImovelService {

    private final ImovelRepository imovelRepository;
    private final UsuarioService usuarioService;

    public ImovelService(ImovelRepository imovelRepository, UsuarioService usuarioService) {
        this.imovelRepository = imovelRepository;
        this.usuarioService = usuarioService;
    }

    public Casa criarCasa(CasaRequestDTO dto) {
        Usuario vendedor = usuarioService.buscarPorId(dto.vendedorId());
        Casa casa = new Casa(
                dto.titulo(), dto.descricao(), dto.preco(), vendedor,
                dto.areaTotal(), dto.quantidadeQuartos(), dto.endereco(),
                dto.quantidadeBanheiros(), dto.vagasGaragem(), dto.possuiQuintal()
        );
        return (Casa) imovelRepository.salvar(casa);
    }

    public Apartamento criarApartamento(ApartamentoRequestDTO dto) {
        Usuario vendedor = usuarioService.buscarPorId(dto.vendedorId());
        Apartamento apartamento = new Apartamento(
                dto.titulo(), dto.descricao(), dto.preco(), vendedor,
                dto.areaTotal(), dto.quantidadeQuartos(), dto.endereco(),
                dto.andar(), dto.quantidadeBanheiros(), dto.vagasGaragem(),
                dto.possuiElevador(), dto.valorCondominio()
        );
        return (Apartamento) imovelRepository.salvar(apartamento);
    }

    public Kitnet criarKitnet(KitnetRequestDTO dto) {
        Usuario vendedor = usuarioService.buscarPorId(dto.vendedorId());
        Kitnet kitnet = new Kitnet(
                dto.titulo(), dto.descricao(), dto.preco(), vendedor,
                dto.areaTotal(), dto.endereco(), dto.quantidadeBanheiros(), dto.mobiliada()
        );
        return (Kitnet) imovelRepository.salvar(kitnet);
    }

    public Terreno criarTerreno(TerrenoRequestDTO dto) {
        Usuario vendedor = usuarioService.buscarPorId(dto.vendedorId());
        Terreno terreno = new Terreno(
                dto.titulo(), dto.descricao(), dto.preco(), vendedor,
                dto.endereco(), dto.largura(), dto.comprimento(), dto.plano()
        );
        return (Terreno) imovelRepository.salvar(terreno);
    }

    public Imovel buscarPorId(UUID id) {
        return imovelRepository.buscarPorId(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Imovel nao encontrado: " + id));
    }

    public List<Imovel> listarTodos() {
        return imovelRepository.listarTodos();
    }

    public List<Imovel> listarPorTipo(TipoImovel tipo) {
        return imovelRepository.listarPorTipo(tipo);
    }

    public List<Imovel> listarPorStatus(StatusAnuncio status) {
        return imovelRepository.listarPorStatus(status);
    }

    public Imovel publicar(UUID id, String solicitanteId) {
        Imovel imovel = buscarPorId(id);
        imovel.publicar(usuarioService.buscarPorId(solicitanteId));
        return imovel;
    }

    public Imovel pausar(UUID id, String solicitanteId) {
        Imovel imovel = buscarPorId(id);
        imovel.pausar(usuarioService.buscarPorId(solicitanteId));
        return imovel;
    }

    public Imovel reativar(UUID id, String solicitanteId) {
        Imovel imovel = buscarPorId(id);
        imovel.reativar(usuarioService.buscarPorId(solicitanteId));
        return imovel;
    }

    public Imovel aprovarAvaliacao(UUID id, String avaliadorId) {
        Imovel imovel = buscarPorId(id);
        imovel.aprovarAvaliacao(usuarioService.buscarPorId(avaliadorId));
        return imovel;
    }

    public Imovel reprovarAvaliacao(UUID id, String avaliadorId) {
        Imovel imovel = buscarPorId(id);
        imovel.reprovarAvaliacao(usuarioService.buscarPorId(avaliadorId));
        return imovel;
    }

    public Imovel iniciarReforma(UUID id, String solicitanteId) {
        Imovel imovel = buscarPorId(id);
        imovel.iniciarReforma(usuarioService.buscarPorId(solicitanteId));
        return imovel;
    }

    public Imovel concluirReforma(UUID id, String solicitanteId) {
        Imovel imovel = buscarPorId(id);
        imovel.concluirReforma(usuarioService.buscarPorId(solicitanteId));
        return imovel;
    }

    public Imovel reservar(UUID id, String interessadoId) {
        Imovel imovel = buscarPorId(id);
        imovel.reservar(usuarioService.buscarPorId(interessadoId));
        return imovel;
    }

    public Imovel cancelarReserva(UUID id, String solicitanteId) {
        Imovel imovel = buscarPorId(id);
        imovel.cancelarReserva(usuarioService.buscarPorId(solicitanteId));
        return imovel;
    }

    public Imovel confirmarVenda(UUID id, String solicitanteId, String compradorId) {
        Imovel imovel = buscarPorId(id);
        imovel.confirmarVenda(
                usuarioService.buscarPorId(solicitanteId),
                usuarioService.buscarPorId(compradorId)
        );
        return imovel;
    }

    public Imovel marcarComoAlugado(UUID id, String solicitanteId) {
        Imovel imovel = buscarPorId(id);
        imovel.marcarComoAlugado(usuarioService.buscarPorId(solicitanteId));
        return imovel;
    }

    public Imovel encerrar(UUID id, String solicitanteId, String motivo) {
        Imovel imovel = buscarPorId(id);
        imovel.encerrar(usuarioService.buscarPorId(solicitanteId), motivo);
        return imovel;
    }

    public Imovel alterarInformacoes(UUID id, AlterarInformacoesImovelRequestDTO dto) {
        Imovel imovel = buscarPorId(id);
        imovel.alterarInformacoes(
                usuarioService.buscarPorId(dto.solicitanteId()),
                dto.titulo(), dto.descricao(), dto.preco(),
                dto.areaTotal(), dto.quantidadeQuartos(), dto.endereco()
        );
        return imovel;
    }
}
