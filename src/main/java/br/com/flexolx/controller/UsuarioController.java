package br.com.flexolx.controller;

import br.com.flexolx.dto.request.AdicionarPerfilRequestDTO;
import br.com.flexolx.dto.request.AlterarSenhaRequestDTO;
import br.com.flexolx.dto.request.CadastroUsuarioRequestDTO;
import br.com.flexolx.dto.response.UsuarioResponseDTO;
import br.com.flexolx.model.enums.TipoUsuario;
import br.com.flexolx.service.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @PostMapping
    public ResponseEntity<UsuarioResponseDTO> cadastrar(@Valid @RequestBody CadastroUsuarioRequestDTO dto) {
        var usuario = usuarioService.cadastrar(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(UsuarioResponseDTO.from(usuario));
    }

    @GetMapping
    public List<UsuarioResponseDTO> listar() {
        return usuarioService.listarTodos().stream().map(UsuarioResponseDTO::from).toList();
    }

    @GetMapping("/{id}")
    public UsuarioResponseDTO buscarPorId(@PathVariable String id) {
        return UsuarioResponseDTO.from(usuarioService.buscarPorId(id));
    }

    @PatchMapping("/{id}/senha")
    public ResponseEntity<Void> alterarSenha(
            @PathVariable String id,
            @Valid @RequestBody AlterarSenhaRequestDTO dto
    ) {
        usuarioService.alterarSenha(id, dto);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{id}/perfis")
    public UsuarioResponseDTO adicionarPerfil(
            @PathVariable String id,
            @Valid @RequestBody AdicionarPerfilRequestDTO dto
    ) {
        return UsuarioResponseDTO.from(usuarioService.adicionarPerfil(id, dto));
    }

    @DeleteMapping("/{id}/perfis/{tipo}")
    public UsuarioResponseDTO removerPerfil(@PathVariable String id, @PathVariable TipoUsuario tipo) {
        return UsuarioResponseDTO.from(usuarioService.removerPerfil(id, tipo));
    }
}
