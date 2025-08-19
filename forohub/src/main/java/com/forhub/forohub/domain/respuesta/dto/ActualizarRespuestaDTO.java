package com.forhub.forohub.domain.respuesta.dto;

import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.NotNull;

public record ActualizarRespuestaDTO(



        @Size(min = 1, max = 1000, message = "El mensaje debe tener entre 1 y 1000 caracteres")
                String mensaje,

        @NotNull(message = "El campo solucion no puede ser nulo")
        Boolean solucion,

        Boolean borrado




) {
}
