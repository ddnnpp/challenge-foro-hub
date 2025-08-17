package com.aluracursos.challengeforohub.controller;

import com.aluracursos.challengeforohub.domain.topico.ListaTopicoDTO;
import com.aluracursos.challengeforohub.domain.topico.Topico;
import com.aluracursos.challengeforohub.domain.topico.TopicoDTO;
import com.aluracursos.challengeforohub.domain.topico.TopicoRepository;
import com.aluracursos.challengeforohub.domain.usuario.Usuario;
import com.aluracursos.challengeforohub.domain.usuario.UsuarioRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/topicos")
public class TopicoController {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private TopicoRepository topicoRepository;

    @Transactional
    @PostMapping
    public ResponseEntity crearTopico(@RequestBody @Valid TopicoDTO datos, UriComponentsBuilder uriComponentsBuilder) {
        Optional<Usuario> autor = usuarioRepository.findById(datos.idAutor());
        Topico topico = new Topico(datos, autor.get());
        topicoRepository.save(topico);

        URI uri = uriComponentsBuilder.path("/topicos/{id}").buildAndExpand(topico.getId()).toUri();

        return ResponseEntity.created(uri).body(new ListaTopicoDTO(topico));
    }

    @GetMapping
    public ResponseEntity<List<ListaTopicoDTO>> listarTopicos() {
        List<ListaTopicoDTO> body = topicoRepository.findAll().stream()
                .map(ListaTopicoDTO::new)
                .toList();
        return ResponseEntity.ok(body);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ListaTopicoDTO> listarTopico(@PathVariable Long id) {
        Optional<Topico> topico = topicoRepository.findById(id);

        return ResponseEntity.ok(new ListaTopicoDTO(topico.get()));
    }

    @Transactional
    @PutMapping("/{id}")
    public ResponseEntity actualiarTopico(@PathVariable Long id, @RequestBody TopicoDTO datos) {
        Optional<Topico> topico = topicoRepository.findById(id);
        if (topico.isPresent()) {
            Optional<Usuario> autor = null;
            if (datos.idAutor() != null) {
                autor = usuarioRepository.findById(datos.idAutor());
            }
            topico.get().actualizarDatos(datos, autor.get());
        }
        return ResponseEntity.ok(new ListaTopicoDTO(topico.get()));
    }

    @Transactional
    @DeleteMapping("/{id}")
    public ResponseEntity eliminarTopico(@PathVariable Long id) {
        Optional<Topico> topico = topicoRepository.findById(id);
        if (topico.isPresent()) {
            topicoRepository.delete(topico.get());
        }
        return ResponseEntity.noContent().build();
    }
}
