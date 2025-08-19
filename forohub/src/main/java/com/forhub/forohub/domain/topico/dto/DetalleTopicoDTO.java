package com.forhub.forohub.domain.topico.dto;

import com.forhub.forohub.domain.curso.Categoria;
import com.forhub.forohub.domain.topico.Estado;
import com.forhub.forohub.domain.topico.Topico;
import org.springframework.cglib.core.Local;

import java.time.LocalDateTime;

public record DetalleTopicoDTO (
        Long id,
        String titulo,
        String mensaje,
        LocalDateTime fechaCreacion,
        LocalDateTime ultimaActualizacion,
        Estado estado,
        String usuario,
        String curso,
        Categoria categoriaCurso
){

    public DetalleTopicoDTO(Topico topico) {
        this(
                topico.getId(),
                topico.getCurso().getName(),       // usamos el nombre del curso como titulo
                topico.getMensaje(),
                topico.getFechaCreacion(),
                topico.getUltimaActualizacion(),
                topico.getEstado(),
                topico.getUsuario().getUsername(),
                topico.getCurso().getName(),
                topico.getCurso().getCategoria()
        );
}
