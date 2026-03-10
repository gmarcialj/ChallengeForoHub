package com.alura.foro_desafio.service;

import com.alura.foro_desafio.domain.curso.*;
import com.alura.foro_desafio.domain.usuario.Usuario;
import com.alura.foro_desafio.infra.exception.ValidacionException;
import com.alura.foro_desafio.infra.security.PermissionValidator;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class CursoService {
    private final CursoRepository cursoRepository;
    private final PermissionValidator permissionValidator;

    @Transactional
    public Curso crearCurso(@Valid DatosRegistroCurso datos, Usuario usuarioAutenticado) {
        permissionValidator.validarEsAdmin(usuarioAutenticado);
        validarCursoNoExiste(datos.nombre());

        var curso = new Curso(datos);
        return cursoRepository.save(curso);
    }

    public Page<DatosDetalleCurso> listarCursos(String categoria, Pageable paginacion) {
        if (categoria != null) {
            try {
                var categoriaEnum = Categoria.valueOf(categoria.toUpperCase());
                return cursoRepository
                        .findByCategoriaAndActivoTrue(categoriaEnum, paginacion)
                        .map(DatosDetalleCurso::new);
            } catch (IllegalArgumentException e) {
                throw new ValidacionException("Categoría no válida: " + categoria);
            }
        }

        return cursoRepository
                .findByActivoTrue(paginacion)
                .map(DatosDetalleCurso::new);
    }

    @Transactional
    public DatosDetalleCurso actualizarCurso(Long id, @Valid DatosActualizacionCurso datos, Usuario usuarioAutenticado) {
        permissionValidator.validarEsAdmin(usuarioAutenticado);
        var curso = cursoValido(id);


        if (!curso.getNombre().equals(datos.nombre())) {
            validarCursoNoExiste(datos.nombre());
        }

        curso.actualizarInfo(datos);
        return new DatosDetalleCurso(curso);
    }

    @Transactional
    public void eliminarCurso(Long id, Usuario usuarioAutenticado) {
        permissionValidator.validarEsAdmin(usuarioAutenticado);
        var curso = cursoValido(id);


        curso.eliminar();
        cursoRepository.save(curso);
    }

    private Curso cursoValido(Long id) {
        var curso = cursoRepository.findById(id)
                .orElseThrow(() -> new ValidacionException("Curso no encontrado"));
        return curso;
    }

    private void validarCursoNoExiste(String nombre) {
        cursoRepository.findByNombreAndActivoTrue(nombre)
                .ifPresent(c -> {
                    throw new ValidacionException("Ya existe un curso activo con ese nombre");
                });
    }
}
