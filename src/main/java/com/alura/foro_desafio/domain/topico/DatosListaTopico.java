package com.alura.foro_desafio.domain.topico;

import com.alura.foro_desafio.domain.curso.DatosDetalleCurso;
import com.alura.foro_desafio.domain.usuario.DatosRespuestaUsuario;

import java.time.LocalDateTime;

public record DatosListaTopico(
        String titulo,
        String mensaje,
        LocalDateTime fechaPublicacion,
        Estado estado,
        DatosRespuestaUsuario autor,
        DatosDetalleCurso curso
) {
    public DatosListaTopico(Topico topico) {
        this(topico.getTitulo(), topico.getMensaje(), topico.getFechaPublicacion(), topico.getEstado(), new DatosRespuestaUsuario(topico.getAutor()), new DatosDetalleCurso(topico.getCurso()));
    }
}
