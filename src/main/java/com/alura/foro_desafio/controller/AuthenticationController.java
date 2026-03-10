package com.alura.foro_desafio.controller;

import com.alura.foro_desafio.domain.usuario.DatosLoginUsuario;
import com.alura.foro_desafio.domain.usuario.DatosRegistroUsuario;
import com.alura.foro_desafio.domain.usuario.DatosRespuestaUsuario;
import com.alura.foro_desafio.infra.security.DatosTokenJWT;
import com.alura.foro_desafio.service.AuthenticationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.UriComponentsBuilder;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthenticationController {
    private final AuthenticationService autenticacionService;

    @PostMapping("/login")
    public ResponseEntity<DatosTokenJWT> iniciarSesion(@RequestBody @Valid DatosLoginUsuario datos) {
        var tokenJWT = autenticacionService.autenticar(datos);
        return ResponseEntity.ok(new DatosTokenJWT(tokenJWT));
    }

    @PostMapping("/register")
    public ResponseEntity<DatosRespuestaUsuario> registrarUsuario(@RequestBody @Valid DatosRegistroUsuario datos,
                                                                  UriComponentsBuilder uriComponentsBuilder) {
        var usuario = autenticacionService.registrarUsuario(datos);

        var uri = uriComponentsBuilder.path("/auth/usuarios/{id}")
                .buildAndExpand(usuario.getId()).toUri();

        return ResponseEntity.created(uri).body(new DatosRespuestaUsuario(usuario));
    }
}
