package com.forhub.forohub.domain.curso.dto;

import com.forhub.forohub.domain.curso.Categoria;
import com.forhub.forohub.domain.curso.Curso;

public record DetalleCursoDTO(
        Long id,
        String name,
        Categoria categoria,
        Boolean activo
) {
    // 🔹 Constructor que recibe la entidad Curso y llena el DTO
    public DetalleCursoDTO(Curso curso) {
        this(
                curso.getId(),
                curso.getName(),
                curso.getCategoria(),
                curso.getActivo()
        );
    }
}

