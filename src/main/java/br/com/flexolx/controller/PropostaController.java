package br.com.flexolx.controller;

import br.com.flexolx.dto.request.ContrapropostaRequestDTO;
import br.com.flexolx.dto.request.PropostaRequestDTO;
import br.com.flexolx.dto.request.RecusaPropostaRequestDTO;
import br.com.flexolx.dto.request.SolicitanteRequestDTO;
import br.com.flexolx.dto.response.PropostaResponseDTO;
import br.com.flexolx.service.PropostaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/propostas")
public class PropostaController {

    private final PropostaService propostaService;

    public PropostaController(PropostaService propostaService) {
        this.propostaService = propostaService;
    }

    @PostMapping
    public ResponseEntity<PropostaResponseDTO> criar(@Valid @RequestBody PropostaRequestDTO dto) {
        var proposta = propostaService.criar(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(PropostaResponseDTO.from(proposta));
    }

    @GetMapping
    public List<PropostaResponseDTO> listar(
            @RequestParam(required = false) UUID imovelId,
            @RequestParam(required = false) String proponenteId
    ) {
        var propostas = imovelId != null ? propostaService.listarPorImovel(imovelId)
                : proponenteId != null ? propostaService.listarPorProponente(proponenteId)
                : propostaService.listarTodas();

        return propostas.stream().map(PropostaResponseDTO::from).toList();
    }

    @GetMapping("/{id}")
    public PropostaResponseDTO buscarPorId(@PathVariable UUID id) {
        return PropostaResponseDTO.from(propostaService.buscarPorId(id));
    }

    @PatchMapping("/{id}/aceitar")
    public PropostaResponseDTO aceitar(@PathVariable UUID id, @Valid @RequestBody SolicitanteRequestDTO dto) {
        return PropostaResponseDTO.from(propostaService.aceitar(id, dto.solicitanteId()));
    }

    @PatchMapping("/{id}/contraproposta")
    public PropostaResponseDTO enviarContraproposta(
            @PathVariable UUID id,
            @Valid @RequestBody ContrapropostaRequestDTO dto
    ) {
        return PropostaResponseDTO.from(propostaService.enviarContraproposta(id, dto));
    }

    @PatchMapping("/{id}/contraproposta/aceitar")
    public PropostaResponseDTO aceitarContraproposta(
            @PathVariable UUID id,
            @Valid @RequestBody SolicitanteRequestDTO dto
    ) {
        return PropostaResponseDTO.from(propostaService.aceitarContraproposta(id, dto.solicitanteId()));
    }

    @PatchMapping("/{id}/contraproposta/recusar")
    public PropostaResponseDTO recusarContraproposta(
            @PathVariable UUID id,
            @Valid @RequestBody SolicitanteRequestDTO dto
    ) {
        return PropostaResponseDTO.from(propostaService.recusarContraproposta(id, dto.solicitanteId()));
    }

    @PatchMapping("/{id}/recusar")
    public PropostaResponseDTO recusar(@PathVariable UUID id, @Valid @RequestBody RecusaPropostaRequestDTO dto) {
        return PropostaResponseDTO.from(propostaService.recusar(id, dto));
    }

    @PatchMapping("/{id}/cancelar")
    public PropostaResponseDTO cancelar(@PathVariable UUID id, @Valid @RequestBody SolicitanteRequestDTO dto) {
        return PropostaResponseDTO.from(propostaService.cancelar(id, dto.solicitanteId()));
    }

    @PatchMapping("/{id}/expirar")
    public PropostaResponseDTO expirar(@PathVariable UUID id) {
        return PropostaResponseDTO.from(propostaService.expirar(id));
    }

    @PatchMapping("/{id}/concluir-venda")
    public PropostaResponseDTO concluirVenda(@PathVariable UUID id, @Valid @RequestBody SolicitanteRequestDTO dto) {
        return PropostaResponseDTO.from(propostaService.concluirVenda(id, dto.solicitanteId()));
    }
}
