package com.alura.foro_desafio.domain.usuario;

import com.alura.foro_desafio.domain.respuesta.Respuesta;
import com.alura.foro_desafio.domain.topico.Topico;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.*;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Entity(name = "Usuario")
@Table(name = "usuarios")
@EqualsAndHashCode(of = "id")
public class Usuario implements UserDetails {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nombre;
    @Setter
    private String email;
    private String password;

    @Enumerated(EnumType.STRING)
    private Rol rol;

    private Boolean activo;

    @OneToMany(mappedBy = "autor", fetch = FetchType.LAZY)
    private List<Topico> topicos;

    @OneToMany(mappedBy = "autor", fetch = FetchType.LAZY)
    private List<Respuesta> respuestas;

    public Usuario(DatosRegistroUsuario datos, String password) {
        this.activo = true;
        this.rol = Rol.USUARIO;
        this.nombre = datos.nombre();
        this.email = datos.email();
        this.password = datos.email();
        this.topicos = new ArrayList<>();
        this.respuestas = new ArrayList<>();
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(new SimpleGrantedAuthority("ROLE_" + this.rol.name()));
    }

    @Override
    public String getUsername() {
        return email;
    }

    @Override
    public String getPassword() {
        return password;
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }

    public void eliminar() {
        this.activo = false;
    }
}
