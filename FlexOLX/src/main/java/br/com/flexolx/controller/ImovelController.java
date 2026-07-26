package br.com.flexolx.controller;

import br.com.flexolx.dto.request.*;
import br.com.flexolx.dto.response.ImovelResponseDTO;
import br.com.flexolx.model.enums.StatusAnuncio;
import br.com.flexolx.model.enums.TipoImovel;
import br.com.flexolx.service.ImovelService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/imoveis")
public class ImovelController {

    private final ImovelService imovelService;

    public ImovelController(ImovelService imovelService) {
        this.imovelService = imovelService;
    }

    // --- criacao por subtipo ---

    @PostMapping("/casas")
    public ResponseEntity<ImovelResponseDTO> criarCasa(@Valid @RequestBody CasaRequestDTO dto) {
        return responder(imovelService.criarCasa(dto));
    }

    @PostMapping("/apartamentos")
    public ResponseEntity<ImovelResponseDTO> criarApartamento(@Valid @RequestBody ApartamentoRequestDTO dto) {
        return responder(imovelService.criarApartamento(dto));
    }

    @PostMapping("/kitnets")
    public ResponseEntity<ImovelResponseDTO> criarKitnet(@Valid @RequestBody KitnetRequestDTO dto) {
        return responder(imovelService.criarKitnet(dto));
    }

    @PostMapping("/terrenos")
    public ResponseEntity<ImovelResponseDTO> criarTerreno(@Valid @RequestBody TerrenoRequestDTO dto) {
        return responder(imovelService.criarTerreno(dto));
    }

    private ResponseEntity<ImovelResponseDTO> responder(br.com.flexolx.model.imovel.Imovel imovel) {
        return ResponseEntity.status(HttpStatus.CREATED).body(ImovelResponseDTO.from(imovel));
    }

    // --- consultas ---

    @GetMapping
    public List<ImovelResponseDTO> listar(
            @RequestParam(required = false) TipoImovel tipo,
            @RequestParam(required = false) StatusAnuncio status
    ) {
        var imoveis = tipo != null ? imovelService.listarPorTipo(tipo)
                : status != null ? imovelService.listarPorStatus(status)
                : imovelService.listarTodos();

        return imoveis.stream().map(ImovelResponseDTO::from).toList();
    }

    @GetMapping("/{id}")
    public ImovelResponseDTO buscarPorId(@PathVariable UUID id) {
        return ImovelResponseDTO.from(imovelService.buscarPorId(id));
    }

    // --- edicao ---

    @PutMapping("/{id}")
    public ImovelResponseDTO alterarInformacoes(
            @PathVariable UUID id,
            @Valid @RequestBody AlterarInformacoesImovelRequestDTO dto
    ) {
        return ImovelResponseDTO.from(imovelService.alterarInformacoes(id, dto));
    }

    // --- transicoes de ciclo de vida do anuncio ---

    @PatchMapping("/{id}/publicar")
    public ImovelResponseDTO publicar(@PathVariable UUID id, @Valid @RequestBody SolicitanteRequestDTO dto) {
        return ImovelResponseDTO.from(imovelService.publicar(id, dto.solicitanteId()));
    }

    @PatchMapping("/{id}/pausar")
    public ImovelResponseDTO pausar(@PathVariable UUID id, @Valid @RequestBody SolicitanteRequestDTO dto) {
        return ImovelResponseDTO.from(imovelService.pausar(id, dto.solicitanteId()));
    }

    @PatchMapping("/{id}/reativar")
    public ImovelResponseDTO reativar(@PathVariable UUID id, @Valid @RequestBody SolicitanteRequestDTO dto) {
        return ImovelResponseDTO.from(imovelService.reativar(id, dto.solicitanteId()));
    }

    @PatchMapping("/{id}/avaliacao/aprovar")
    public ImovelResponseDTO aprovarAvaliacao(@PathVariable UUID id, @Valid @RequestBody SolicitanteRequestDTO dto) {
        return ImovelResponseDTO.from(imovelService.aprovarAvaliacao(id, dto.solicitanteId()));
    }

    @PatchMapping("/{id}/avaliacao/reprovar")
    public ImovelResponseDTO reprovarAvaliacao(@PathVariable UUID id, @Valid @RequestBody SolicitanteRequestDTO dto) {
        return ImovelResponseDTO.from(imovelService.reprovarAvaliacao(id, dto.solicitanteId()));
    }

    @PatchMapping("/{id}/reforma/iniciar")
    public ImovelResponseDTO iniciarReforma(@PathVariable UUID id, @Valid @RequestBody SolicitanteRequestDTO dto) {
        return ImovelResponseDTO.from(imovelService.iniciarReforma(id, dto.solicitanteId()));
    }

    @PatchMapping("/{id}/reforma/concluir")
    public ImovelResponseDTO concluirReforma(@PathVariable UUID id, @Valid @RequestBody SolicitanteRequestDTO dto) {
        return ImovelResponseDTO.from(imovelService.concluirReforma(id, dto.solicitanteId()));
    }

    @PatchMapping("/{id}/reservar")
    public ImovelResponseDTO reservar(@PathVariable UUID id, @Valid @RequestBody ReservarImovelRequestDTO dto) {
        return ImovelResponseDTO.from(imovelService.reservar(id, dto.interessadoId()));
    }

    @PatchMapping("/{id}/cancelar-reserva")
    public ImovelResponseDTO cancelarReserva(@PathVariable UUID id, @Valid @RequestBody SolicitanteRequestDTO dto) {
        return ImovelResponseDTO.from(imovelService.cancelarReserva(id, dto.solicitanteId()));
    }

    @PatchMapping("/{id}/confirmar-venda")
    public ImovelResponseDTO confirmarVenda(@PathVariable UUID id, @Valid @RequestBody ConfirmarVendaRequestDTO dto) {
        return ImovelResponseDTO.from(imovelService.confirmarVenda(id, dto.solicitanteId(), dto.compradorId()));
    }

    @PatchMapping("/{id}/marcar-alugado")
    public ImovelResponseDTO marcarComoAlugado(@PathVariable UUID id, @Valid @RequestBody SolicitanteRequestDTO dto) {
        return ImovelResponseDTO.from(imovelService.marcarComoAlugado(id, dto.solicitanteId()));
    }

    @PatchMapping("/{id}/encerrar")
    public ImovelResponseDTO encerrar(@PathVariable UUID id, @Valid @RequestBody EncerrarAnuncioRequestDTO dto) {
        return ImovelResponseDTO.from(imovelService.encerrar(id, dto.solicitanteId(), dto.motivo()));
    }
}
