package com.alura.foro_desafio.infra.security;

public class RoleConstants {
    public static final String USUARIO = "USUARIO";
    public static final String MODERADOR = "MODERATOR";
    public static final String ADMIN = "ADMIN";

    public static final String HAS_ROLE_USUARIO = "hasRole('USUARIO')";
    public static final String HAS_ROLE_MODERADOR = "hasRole('MODERADOR')";
    public static final String HAS_ROLE_ADMIN = "hasRole('ADMIN')";

    public static final String HAS_ROLE_USUARIO_OR_MODERADOR = "hasAnyRole('USER', 'MODERADOR', 'ADMIN')";
    public static final String HAS_ROLE_MODERADOR_OR_ADMIN = "hasAnyRole('MODERADOR', 'ADMIN')";
    public static final String HAS_ROLE_ADMIN_ONLY = "hasRole('ADMIN')";

    private RoleConstants() {
    }
}
