package com.alura.foro_desafio.domain.respuesta;

import jakarta.validation.constraints.NotBlank;

public record DatosRegistroRespuesta(
        @NotBlank(message = "El mensaje es obligatorio")
        String mensaje,

        @NotBlank(message = "El tópico es obligatorio")
        Long idTopico
) {
}
