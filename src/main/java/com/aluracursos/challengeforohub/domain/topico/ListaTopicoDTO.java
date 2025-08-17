package com.aluracursos.challengeforohub.domain.topico;

import com.aluracursos.challengeforohub.domain.usuario.Usuario;

import java.time.LocalDateTime;

public record ListaTopicoDTO(
        Long id,
        String titulo,
        String mensaje,
        LocalDateTime fechaCreacion,
        Long autor
) {
    public ListaTopicoDTO(Topico datos) {
        this(datos.getId(), datos.getTitulo(), datos.getMensaje(), datos.getFechaCreacion(), datos.getAutor().getId());
    }
}
