package com.forhub.forohub.domain.respuesta.repository;

import com.forhub.forohub.domain.respuesta.Respuesta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface RespuestaRepository extends JpaRepository<Respuesta, Long> {

    // Devuelve todas las respuestas de un tópico, paginadas
    Page<Respuesta> findAllByTopicoId(Long topicoId, Pageable pageable);

    // Devuelve todas las respuestas de un usuario, paginadas
    Page<Respuesta> findAllByUsuarioId(Long usuarioId, Pageable pageable);

    // Devuelve un proxy de todas las respuestas de un tópico (para modificar sin cargar datos)
    Respuesta getReferenceByTopicoId(Long topicoId);

    // Devuelve un proxy de todas las respuestas de un usuario
    Respuesta getReferenceByUsuarioId(Long usuarioId);


}

