package com.alura.foro_desafio.domain.respuesta;

import jakarta.validation.constraints.NotBlank;

public record DatosActualizacionRespuesta(
        @NotBlank String mensaje
) {
}
