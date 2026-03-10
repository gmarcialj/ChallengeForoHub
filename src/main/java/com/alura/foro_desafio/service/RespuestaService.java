package com.alura.foro_desafio.service;

import com.alura.foro_desafio.domain.respuesta.*;
import com.alura.foro_desafio.domain.topico.Topico;
import com.alura.foro_desafio.domain.topico.TopicoRepository;
import com.alura.foro_desafio.domain.usuario.Usuario;
import com.alura.foro_desafio.domain.usuario.UsuarioRepository;
import com.alura.foro_desafio.infra.exception.ValidacionException;
import com.alura.foro_desafio.infra.security.PermissionValidator;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class RespuestaService {
    private final RespuestaRepository respuestaRepository;
    private final TopicoRepository topicoRepository;
    private final UsuarioRepository usuarioRepository;
    private final PermissionValidator permissionValidator;

    @Transactional
    public Respuesta crearRespuesta(DatosRegistroRespuesta datos, Usuario autor) {
        var topico = obtenerTopicoActivo(datos.idTopico());

        var respuesta = new Respuesta(datos, topico, autor);
        topico.agregarRespuesta(respuesta);

        return respuestaRepository.save(respuesta);
    }

    public Page<DatosDetalleRespuesta> listarRespuestas(
            Long idTopico,
            Long idUsuario,
            Pageable paginacion
    ) {
        if (idTopico == null && idUsuario == null) {
            throw new ValidacionException("Debe proporcionar al menos un filtro: idTopico o idUsuario");
        }

        if (idTopico != null && idUsuario != null) {
            var topico = obtenerTopico(idTopico);
            validarUsuarioExiste(idUsuario);

            return respuestaRepository
                    .findByTopicoAndAutorIdAndActivoTrue(topico, idUsuario, paginacion)
                    .map(DatosDetalleRespuesta::new);
        }

        if (idTopico != null) {
            var topico = obtenerTopico(idTopico);

            return respuestaRepository
                    .findByTopicoAndActivoTrue(topico, paginacion)
                    .map(DatosDetalleRespuesta::new);
        }

        validarUsuarioExiste(idUsuario);

        return respuestaRepository
                .findByAutorIdAndActivoTrue(idUsuario, paginacion)
                .map(DatosDetalleRespuesta::new);
    }

    public DatosDetalleRespuesta obtenerRespuesta(Long id) {
        var respuesta = obtenerRespuestaPorId(id);
        return new DatosDetalleRespuesta(respuesta);
    }

    @Transactional
    public Respuesta actualizarRespuesta(
            Long id,
            DatosActualizacionRespuesta datos,
            Usuario usuarioAutenticado
    ) {
        var respuesta = obtenerRespuestaActiva(id);

        permissionValidator.validarPermisoModificacion(
                usuarioAutenticado,
                respuesta.getAutor().getId(),
                "No tienes permiso para actualizar esta respuesta"
        );

        respuesta.setMensaje(datos.mensaje());
        return respuesta;
    }

    @Transactional
    public Respuesta marcarComoSolucion(Long idRespuesta, Usuario usuarioAutenticado) {
        var respuesta = obtenerRespuestaActiva(idRespuesta);

        // Solo el autor del tópico, MODERATOR o ADMIN pueden marcar como solución
        boolean esAutorDelTopico = respuesta.getTopico().getAutor().getId().equals(usuarioAutenticado.getId());
        boolean tienePrivilegios = permissionValidator.tienePrivilegiosElevados(usuarioAutenticado);

        if (!esAutorDelTopico && !tienePrivilegios) {
            throw new ValidacionException("Solo el autor del tópico, moderadores o administradores pueden marcar respuestas como solución");
        }

        respuesta.marcarSolucionado();
        return respuesta;
    }

    @Transactional
    public void eliminarRespuesta(Long id, Usuario usuarioAutenticado) {
        var respuesta = obtenerRespuestaActiva(id);

        permissionValidator.validarPermisoModificacion(
                usuarioAutenticado,
                respuesta.getAutor().getId(),
                "No tienes permiso para eliminar esta respuesta"
        );

        respuesta.eliminar();
    }

    private Respuesta obtenerRespuestaPorId(Long id) {
        return respuestaRepository.findById(id)
                .orElseThrow(() -> new ValidacionException("Respuesta no encontrada"));
    }

    private Respuesta obtenerRespuestaActiva(Long id) {
        var respuesta = obtenerRespuestaPorId(id);

        if (!respuesta.isActivo()) {
            throw new ValidacionException("No se puede operar sobre una respuesta inactiva");
        }
        return respuesta;
    }

    private Topico obtenerTopico(Long idTopico) {
        return topicoRepository.findById(idTopico)
                .orElseThrow(() -> new ValidacionException("Tópico no encontrado"));
    }

    private Topico obtenerTopicoActivo(Long idTopico) {
        var topico = obtenerTopico(idTopico);

        if (!topico.isActivo()) {
            throw new ValidacionException("No se puede responder a un tópico inactivo");
        }
        return topico;
    }

    private void validarUsuarioExiste(Long idUsuario) {
        usuarioRepository.findById(idUsuario)
                .orElseThrow(() -> new ValidacionException("Usuario no encontrado"));
    }
}
