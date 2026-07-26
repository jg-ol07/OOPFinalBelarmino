package br.com.flexolx.dto.request;

import br.com.flexolx.model.enums.TipoUsuario;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * DTO de cadastro de usuario.
 * <p>
 * O campo {@code registroProfissional} e usado de forma condicional conforme
 * o {@code tipoPerfilInicial}: CNPJ (Imobiliaria), CRECI (Corretor) ou
 * CNAI (Avaliador). Para Cliente e Proprietario Direto ele e ignorado.
 * O cadastro publico nao permite {@code ADMINISTRADOR} como perfil inicial.
 * </p>
 */
public record CadastroUsuarioRequestDTO(
        @NotBlank String nome,
        @NotBlank String email,
        @NotBlank String senha,
        @NotBlank String telefone,
        @NotNull TipoUsuario tipoPerfilInicial,
        String registroProfissional
) {}
