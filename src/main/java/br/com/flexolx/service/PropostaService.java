package br.com.flexolx.service;

import br.com.flexolx.dto.request.ContrapropostaRequestDTO;
import br.com.flexolx.dto.request.PropostaRequestDTO;
import br.com.flexolx.dto.request.RecusaPropostaRequestDTO;
import br.com.flexolx.exception.RecursoNaoEncontradoException;
import br.com.flexolx.model.imovel.Imovel;
import br.com.flexolx.model.proposta.Proposta;
import br.com.flexolx.model.usuario.Usuario;
import br.com.flexolx.repository.PropostaRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

/**
 * Orquestra os casos de uso de propostas de compra, delegando as regras de
 * transicao de estado para a classe {@link Proposta} do dominio.
 */
@Service
public class PropostaService {

    private final PropostaRepository propostaRepository;
    private final ImovelService imovelService;
    private final UsuarioService usuarioService;

    public PropostaService(
            PropostaRepository propostaRepository,
            ImovelService imovelService,
            UsuarioService usuarioService
    ) {
        this.propostaRepository = propostaRepository;
        this.imovelService = imovelService;
        this.usuarioService = usuarioService;
    }

    public Proposta criar(PropostaRequestDTO dto) {
        Imovel imovel = imovelService.buscarPorId(UUID.fromString(dto.imovelId()));
        Usuario proponente = usuarioService.buscarPorId(dto.proponenteId());

        Proposta proposta = new Proposta(
                imovel, proponente, dto.valorOfertado(), dto.formaPagamento(),
                dto.mensagem(), dto.validadeEm()
        );

        return propostaRepository.salvar(proposta);
    }

    public Proposta buscarPorId(UUID id) {
        return propostaRepository.buscarPorId(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Proposta nao encontrada: " + id));
    }

    public List<Proposta> listarTodas() {
        return propostaRepository.listarTodas();
    }

    public List<Proposta> listarPorImovel(UUID imovelId) {
        return propostaRepository.listarPorImovel(imovelId);
    }

    public List<Proposta> listarPorProponente(String proponenteId) {
        return propostaRepository.listarPorProponente(proponenteId);
    }

    public Proposta aceitar(UUID id, String vendedorId) {
        Proposta proposta = buscarPorId(id);
        proposta.aceitar(usuarioService.buscarPorId(vendedorId));
        return proposta;
    }

    public Proposta enviarContraproposta(UUID id, ContrapropostaRequestDTO dto) {
        Proposta proposta = buscarPorId(id);
        proposta.enviarContraproposta(usuarioService.buscarPorId(dto.vendedorId()), dto.novoValor());
        return proposta;
    }

    public Proposta aceitarContraproposta(UUID id, String solicitanteId) {
        Proposta proposta = buscarPorId(id);
        proposta.aceitarContraproposta(usuarioService.buscarPorId(solicitanteId));
        return proposta;
    }

    public Proposta recusar(UUID id, RecusaPropostaRequestDTO dto) {
        Proposta proposta = buscarPorId(id);
        proposta.recusar(usuarioService.buscarPorId(dto.vendedorId()), dto.motivo());
        return proposta;
    }

    public Proposta recusarContraproposta(UUID id, String solicitanteId) {
        Proposta proposta = buscarPorId(id);
        proposta.recusarContraproposta(usuarioService.buscarPorId(solicitanteId));
        return proposta;
    }

    public Proposta cancelar(UUID id, String solicitanteId) {
        Proposta proposta = buscarPorId(id);
        proposta.cancelar(usuarioService.buscarPorId(solicitanteId));
        return proposta;
    }

    public Proposta expirar(UUID id) {
        Proposta proposta = buscarPorId(id);
        proposta.expirar();
        return proposta;
    }

    public Proposta concluirVenda(UUID id, String vendedorId) {
        Proposta proposta = buscarPorId(id);
        proposta.concluirVenda(usuarioService.buscarPorId(vendedorId));
        return proposta;
    }
}
