package com.forhub.forohub.domain.topico.dto;

import com.forhub.forohub.domain.topico.Estado;

public record ActualizarTopicoDTO (
        String titulo,
        String mensaje,
        Estado estado,
        Long cursoId
){

}
