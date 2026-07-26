package br.com.flexolx.dto.response;

import br.com.flexolx.model.usuario.Usuario;

import java.util.List;

/**
 * Nunca exponha a classe {@link Usuario} diretamente na API: ela guarda o hash
 * da senha e o salt. Este DTO expoe somente os dados seguros para o front-end.
 */
public record UsuarioResponseDTO(
        String id,
        String nome,
        String email,
        String telefone,
        List<String> perfis
) {
    public static UsuarioResponseDTO from(Usuario usuario) {
        return new UsuarioResponseDTO(
                usuario.getId(),
                usuario.getNome(),
                usuario.getEmail(),
                usuario.getTelefone(),
                usuario.getPerfis().stream()
                        .map(p -> p.getTipo().name())
                        .toList()
        );
    }
}
