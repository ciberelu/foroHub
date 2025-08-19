package com.forhub.forohub.domain.curso.dto;

import com.forhub.forohub.domain.curso.Categoria;
import jakarta.validation.constraints.Size;

public record ActualizarCursoDTO(

        @Size(min = 3, max = 100, message = "El nombre debe tener entre 3 y 100 caracteres")
        String name,

        Categoria categoria,

        Boolean activo
) {}
