package com.aluracursos.challengeforohub.domain.topico;

import com.aluracursos.challengeforohub.domain.curso.Curso;
import com.fasterxml.jackson.annotation.JsonAlias;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

public record TopicoDTO(
        @NotBlank String titulo,
        @NotBlank String mensaje,
        @JsonAlias("autor")
        @NotNull Long idAutor,
        @NotNull Curso curso
) {
}
