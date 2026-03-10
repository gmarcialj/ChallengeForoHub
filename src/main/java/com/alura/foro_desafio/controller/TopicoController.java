package com.alura.foro_desafio.controller;

import com.alura.foro_desafio.domain.topico.DatosActualizacionTopico;
import com.alura.foro_desafio.domain.topico.DatosDetalleTopico;
import com.alura.foro_desafio.domain.topico.DatosListaTopico;
import com.alura.foro_desafio.domain.topico.DatosRegistroTopico;
import com.alura.foro_desafio.domain.usuario.Usuario;
import com.alura.foro_desafio.service.TopicoService;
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

@RequestMapping("/topicos")
@RestController
@RequiredArgsConstructor
public class TopicoController {
    private final TopicoService topicoService;


    @PostMapping
    @PreAuthorize(HAS_ROLE_USUARIO_OR_MODERADOR)
    public ResponseEntity<DatosDetalleTopico> registrarTopico(
            @RequestBody @Valid DatosRegistroTopico datos,
            @AuthenticationPrincipal Usuario usuarioAutenticado,
            UriComponentsBuilder uriComponentsBuilder
    ) {
        var topico = topicoService.crearTopico(datos, usuarioAutenticado);

        var uri = uriComponentsBuilder.path("/topicos/{id}")
                .buildAndExpand(topico.getId()).toUri();

        return ResponseEntity.created(uri).body(new DatosDetalleTopico(topico));
    }

    @GetMapping
    public ResponseEntity<Page<DatosListaTopico>> listarTopicos(
            @PageableDefault(size = 10, sort = {"fechaCreacion"}, direction = Sort.Direction.ASC) Pageable paginacion
    ) {
        var page = topicoService.listarTopicos(paginacion);
        return ResponseEntity.ok(page);
    }

    @GetMapping("/{id}")
    public ResponseEntity<DatosDetalleTopico> detallarTopico(@PathVariable Long id) {
        var detalle = topicoService.obtenerDetalle(id);
        return ResponseEntity.ok(detalle);
    }


    @PutMapping("/{id}")
    @PreAuthorize(HAS_ROLE_USUARIO_OR_MODERADOR)
    public ResponseEntity<DatosDetalleTopico> actualizarTopico(
            @PathVariable Long id,
            @RequestBody @Valid DatosActualizacionTopico datos,
            @AuthenticationPrincipal Usuario usuarioAutenticado
    ) {
        var detalle = topicoService.actualizarTopico(id, datos, usuarioAutenticado);
        return ResponseEntity.ok(detalle);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize(HAS_ROLE_USUARIO_OR_MODERADOR)
    public ResponseEntity<Void> eliminarTopico(
            @PathVariable Long id,
            @AuthenticationPrincipal Usuario usuarioAutenticado
    ) {
        topicoService.eliminarTopico(id, usuarioAutenticado);
        return ResponseEntity.noContent().build();
    }
}
