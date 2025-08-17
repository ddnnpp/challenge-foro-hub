package com.aluracursos.challengeforohub.controller;

import com.aluracursos.challengeforohub.domain.usuario.AuthService;
import com.aluracursos.challengeforohub.domain.usuario.Usuario;
import com.aluracursos.challengeforohub.domain.usuario.UsuarioAutenticacionDTO;
import com.aluracursos.challengeforohub.infra.security.TokenDTO;
import com.aluracursos.challengeforohub.infra.security.TokenService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/login")
public class AutenticacionController {

    @Autowired
    private TokenService tokenService;

    @Autowired
    private AuthenticationManager manager;

    @PostMapping
    public ResponseEntity iniciarSesion(@RequestBody @Valid UsuarioAutenticacionDTO datos) {

        var AuthToken = new UsernamePasswordAuthenticationToken(datos.email(), datos.password());
        var autenticacion = manager.authenticate(AuthToken);

        //El Token que devolvemos al usuario
        var tokenJWT = tokenService.generarToken((Usuario) autenticacion.getPrincipal());

        return ResponseEntity.ok(new TokenDTO(tokenJWT));
    }
}
