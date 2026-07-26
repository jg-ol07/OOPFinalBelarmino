package br.com.flexolx.dto.request;

import jakarta.validation.constraints.NotBlank;

/** Corpo minimo para acoes que so exigem identificar quem esta solicitando (publicar, pausar, etc). */
public record SolicitanteRequestDTO(@NotBlank String solicitanteId) {}
