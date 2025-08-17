package com.aluracursos.challengeforohub.domain.usuario;

import jakarta.validation.constraints.NotBlank;

public record UsuarioAutenticacionDTO(
        @NotBlank String email,
        @NotBlank String password
) {
}
