package br.com.flexolx.controller;

import br.com.flexolx.dto.request.LoginRequestDTO;
import br.com.flexolx.dto.response.UsuarioResponseDTO;
import br.com.flexolx.service.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Endpoint de autenticacao.
 * <p>
 * MVP: devolve os dados do usuario autenticado, sem token. Para producao,
 * troque o corpo deste metodo por geracao de um JWT (ex: com a biblioteca
 * jjwt) e adicione Spring Security para validar o token nas demais rotas.
 * </p>
 */
@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UsuarioService usuarioService;

    public AuthController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @PostMapping("/login")
    public UsuarioResponseDTO login(@Valid @RequestBody LoginRequestDTO dto) {
        return UsuarioResponseDTO.from(usuarioService.autenticar(dto));
    }
}
