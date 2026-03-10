package com.alura.foro_desafio.domain.usuario;

public record DatosRespuestaUsuario(
        Long id,
        String nombre,
        String email,
        Rol rol
) {
    public DatosRespuestaUsuario(Usuario usuario) {
        this(usuario.getId(), usuario.getNombre(), usuario.getEmail(), usuario.getRol());
    }
}
