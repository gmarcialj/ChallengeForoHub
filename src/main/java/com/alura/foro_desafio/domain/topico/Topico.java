package com.alura.foro_desafio.domain.topico;

import com.alura.foro_desafio.domain.curso.Curso;
import com.alura.foro_desafio.domain.respuesta.Respuesta;
import com.alura.foro_desafio.domain.usuario.Usuario;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Entity(name = "Topico")
@Table(name = "topicos")
public class Topico {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String titulo;
    private String mensaje;
    private Boolean activo;

    @Column(name = "fecha_publicacion")
    private LocalDateTime fechaPublicacion;

    @Enumerated(EnumType.STRING)
    private Estado estado;

    @ManyToOne
    @JoinColumn(name = "autor_id")
    private Usuario autor;

    @ManyToOne
    @JoinColumn(name = "curso_id")
    private Curso curso;

    @OneToMany(mappedBy = "topico", cascade = CascadeType.ALL)
    private List<Respuesta> respuestas;

    public Topico(DatosRegistroTopico datos, Usuario autor, Curso curso) {
        this.activo = true;
        this.titulo = datos.titulo();
        this.mensaje = datos.mensaje();
        this.fechaPublicacion = LocalDateTime.now();
        this.estado = Estado.ABIERTO;
        this.autor = autor;
        this.curso = curso;
        this.respuestas = new ArrayList<>();
    }

    public void actualizarInfo(DatosActualizacionTopico datos) {
        if (datos.titulo() != null) {
            this.titulo = datos.titulo();
        }

        if (datos.mensaje() != null) {
            this.mensaje = datos.mensaje();
        }

        if (datos.estado() != null) {
            this.estado = datos.estado();
        }
    }

    public void eliminar() {
        this.activo = false;

        this.respuestas.stream()
                .filter(Respuesta::isActivo)
                .forEach(Respuesta::eliminar);
    }

    public void agregarRespuesta(Respuesta respuesta) {
        this.respuestas.add(respuesta);
    }

    public boolean isActivo() {
        return activo;
    }
}
