package com.alura.foro_desafio.domain.respuesta;

import com.alura.foro_desafio.domain.topico.Topico;
import com.alura.foro_desafio.domain.usuario.Usuario;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Entity(name = "Respuesta")
@Table(name = "respuestas")
public class Respuesta {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Setter
    private String mensaje;

    private Boolean activo;

    @ManyToOne
    @JoinColumn(name = "id_topico")
    private Topico topico;

    private LocalDateTime fechaPublicacion;

    @ManyToOne
    @JoinColumn(name = "id_usuario")
    private Usuario autor;

    @Setter
    private Boolean solucion;

    public Respuesta(DatosRegistroRespuesta datos, Topico topico, Usuario autor) {
        this.activo = true;
        this.mensaje = datos.mensaje();
        this.topico = topico;
        this.fechaPublicacion = LocalDateTime.now();
        this.autor = autor;
        this.solucion = false;
    }

    public void marcarSolucionado() {
        this.solucion = true;
    }

    public void eliminar() {
        this.activo = false;
    }

    public boolean isActivo() {
        return this.activo;
    }

    public Boolean isSolucion() {
        return this.solucion;
    }
}
