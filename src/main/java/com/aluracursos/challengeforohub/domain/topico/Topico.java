package com.aluracursos.challengeforohub.domain.topico;

import com.aluracursos.challengeforohub.domain.curso.Curso;
import com.aluracursos.challengeforohub.domain.usuario.Usuario;
import jakarta.persistence.*;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity(name = "topico")
@Table(name = "topicos")
@Getter
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(of = "id")
public class Topico {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(unique = true)
    private String titulo;
    private String mensaje;
    private LocalDateTime fechaCreacion;
    private String status;
    @ManyToOne
    @JoinColumn(name = "usuario_id", nullable = false)
    private Usuario autor;
    @Enumerated(EnumType.STRING)
    private Curso curso;

    public Topico(TopicoDTO datos, Usuario autor) {
        this.titulo = datos.titulo();
        this.mensaje = datos.mensaje();
        this.fechaCreacion = LocalDateTime.now();
        this.status = "ACTIVO";
        this.autor = autor;
        this.curso = datos.curso();

    }

    public void actualizarDatos(TopicoDTO datos, Usuario autor) {
        if (datos.titulo() != null) {
            this.titulo = datos.titulo();
        }
        if (datos.mensaje() != null) {
            this.mensaje = datos.mensaje();
        }
        if (datos.idAutor() != null) {
            this.autor = autor;
        }
        if (datos.curso() != null) {
            this.curso = datos.curso();
        }
    }
}
