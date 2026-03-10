package com.alura.foro_desafio.domain.respuesta;

import com.alura.foro_desafio.domain.usuario.DatosRespuestaUsuario;

import java.time.LocalDateTime;

public record DatosDetalleRespuesta(
        Long idRespuesta,
        String mensaje,
        Long idTopico,
        LocalDateTime fechaPublicacion,
        DatosRespuestaUsuario autor,
        Boolean solucion
) {
    public DatosDetalleRespuesta(Respuesta respuesta) {
        this(respuesta.getId(), respuesta.getMensaje(), respuesta.getId(), respuesta.getFechaPublicacion(), new DatosRespuestaUsuario(respuesta.getAutor()), respuesta.isSolucion());
    }
}
