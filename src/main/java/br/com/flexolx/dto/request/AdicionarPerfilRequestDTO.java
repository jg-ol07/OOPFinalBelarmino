package br.com.flexolx.dto.request;

import br.com.flexolx.model.enums.TipoUsuario;
import jakarta.validation.constraints.NotNull;

public record AdicionarPerfilRequestDTO(
        @NotNull TipoUsuario tipo,
        String registroProfissional
) {}
