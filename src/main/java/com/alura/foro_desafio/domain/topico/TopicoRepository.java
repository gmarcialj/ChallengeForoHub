package com.alura.foro_desafio.domain.topico;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface TopicoRepository extends JpaRepository<Topico, Long> {
    boolean existsByTituloAndMensajeAndActivoTrue(String titulo, String mensaje);

    boolean existsByTituloAndMensajeAndIdNotAndActivoTrue(String titulo, String mensaje, Long id);

    Page<Topico> findAllByActivoTrue(Pageable paginacion);

    Optional<Topico> findById(Long idTopico);
}
