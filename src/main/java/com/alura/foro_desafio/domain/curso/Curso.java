package com.alura.foro_desafio.domain.curso;

import com.alura.foro_desafio.domain.topico.Topico;
import jakarta.persistence.*;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Entity(name = "Curso")
@Table(name = "cursos")
public class Curso {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nombre;
    private Boolean activo;

    @Enumerated(EnumType.STRING)
    private Categoria categoria;

    @OneToMany(mappedBy = "curso", fetch = FetchType.LAZY)
    private List<Topico> topicos;

    public Curso(DatosRegistroCurso datos) {
        this.activo = true;
        this.nombre = datos.nombre();
        this.categoria = Categoria.valueOf(datos.categoria().toUpperCase());
        this.topicos = new ArrayList<>();
    }

    public void actualizarInfo(@Valid DatosActualizacionCurso datos) {
        if (datos.nombre() != null) {
            this.nombre = datos.nombre();
        }

        if (datos.categoria() != null) {
            this.categoria = Categoria.valueOf(datos.categoria().toUpperCase());
        }
    }

    public void eliminar() {
        this.activo = false;
    }

    public boolean isActivo() {
        return this.activo;
    }
}
