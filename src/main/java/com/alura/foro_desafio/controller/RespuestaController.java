package com.alura.foro_desafio.controller;

import com.alura.foro_desafio.domain.respuesta.DatosActualizacionRespuesta;
import com.alura.foro_desafio.domain.respuesta.DatosDetalleRespuesta;
import com.alura.foro_desafio.domain.respuesta.DatosRegistroRespuesta;
import com.alura.foro_desafio.domain.usuario.Usuario;
import com.alura.foro_desafio.service.RespuestaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import static com.alura.foro_desafio.infra.security.RoleConstants.*;

@RequestMapping("/respuestas")
@RestController
@RequiredArgsConstructor
public class RespuestaController {
    private final RespuestaService respuestaService;

    @PostMapping
    @PreAuthorize(HAS_ROLE_USUARIO_OR_MODERADOR)
    public ResponseEntity<DatosDetalleRespuesta> registrarRespuesta(
            @RequestBody @Valid DatosRegistroRespuesta datos,
            @AuthenticationPrincipal Usuario usuarioAutenticado,
            UriComponentsBuilder uriComponentsBuilder
    ) {
        var respuesta = respuestaService.crearRespuesta(datos, usuarioAutenticado);

        var uri = uriComponentsBuilder.path("/respuestas/{id}")
                .buildAndExpand(respuesta.getId()).toUri();

        return ResponseEntity.created(uri).body(new DatosDetalleRespuesta(respuesta));
    }

    @GetMapping
    public ResponseEntity<Page<DatosDetalleRespuesta>> listarRespuestas(
            @RequestParam(required = false) Long idTopico,
            @RequestParam(required = false) Long idUsuario,
            @PageableDefault(size = 10, sort = {"fechaCreacion"}, direction = Sort.Direction.ASC) Pageable paginacion
    ) {
        var page = respuestaService.listarRespuestas(idTopico, idUsuario, paginacion);
        return ResponseEntity.ok(page);
    }

    @GetMapping("/{id}")
    public ResponseEntity<DatosDetalleRespuesta> obtenerRespuesta(@PathVariable Long id) {
        var respuesta = respuestaService.obtenerRespuesta(id);
        return ResponseEntity.ok(respuesta);
    }

    @PutMapping("/{id}")
    @PreAuthorize(HAS_ROLE_USUARIO_OR_MODERADOR)
    public ResponseEntity<DatosDetalleRespuesta> actualizarRespuesta(
            @PathVariable Long id,
            @RequestBody @Valid DatosActualizacionRespuesta datos,
            @AuthenticationPrincipal Usuario usuarioAutenticado
    ) {
        var respuestaActualizada = respuestaService.actualizarRespuesta(id, datos, usuarioAutenticado);
        return ResponseEntity.ok(new DatosDetalleRespuesta(respuestaActualizada));
    }

    @PatchMapping("/{id}/solucion")
    @PreAuthorize(HAS_ROLE_USUARIO_OR_MODERADOR)
    public ResponseEntity<DatosDetalleRespuesta> marcarComoSolucion(
            @PathVariable Long id,
            @AuthenticationPrincipal Usuario usuarioAutenticado
    ) {
        var respuesta = respuestaService.marcarComoSolucion(id, usuarioAutenticado);
        return ResponseEntity.ok(new DatosDetalleRespuesta(respuesta));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize(HAS_ROLE_USUARIO_OR_MODERADOR)
    public ResponseEntity<Void> eliminarRespuesta(
            @PathVariable Long id,
            @AuthenticationPrincipal Usuario usuarioAutenticado
    ) {
        respuestaService.eliminarRespuesta(id, usuarioAutenticado);
        return ResponseEntity.noContent().build();
    }
}
