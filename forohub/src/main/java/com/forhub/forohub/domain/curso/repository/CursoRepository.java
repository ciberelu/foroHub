package com.forhub.forohub.domain.curso.repository;

import com.forhub.forohub.domain.curso.Curso;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CursoRepository extends JpaRepository<Curso, Long> {

    // Buscar cursos activos con paginación
    Page<Curso> findAllByActivoTrue(Pageable pageable);
}
