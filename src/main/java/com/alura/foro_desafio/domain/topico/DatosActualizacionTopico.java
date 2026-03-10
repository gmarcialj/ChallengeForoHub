package com.alura.foro_desafio.domain.topico;

public record DatosActualizacionTopico(
        Long id,
        String titulo,
        String mensaje,
        Estado estado
) {
}
