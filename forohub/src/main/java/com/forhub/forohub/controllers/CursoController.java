package com.forhub.forohub.controllers;

import com.forhub.forohub.domain.curso.Curso;
import com.forhub.forohub.domain.curso.dto.ActualizarCursoDTO;
import com.forhub.forohub.domain.curso.dto.CrearCursoDTO;
import com.forhub.forohub.domain.curso.dto.DetalleCursoDTO;
import com.forhub.forohub.domain.curso.repository.CursoRepository;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping("/cursos")
@SecurityRequirement(name = "bearer-key")
@Tag(name = "Cursos", description = "Endpoints para gestión de cursos")
public class CursoController {

    @Autowired
    private CursoRepository repository;

    @PostMapping
    @Transactional
    @Operation(summary = "Registrar un nuevo curso en la base de datos")
    public ResponseEntity<DetalleCursoDTO> crearCurso(@RequestBody @Valid CrearCursoDTO crearCursoDTO) {
        Curso curso = new Curso(crearCursoDTO);
        repository.save(curso);// Convertir a DTO de detalle
        DetalleCursoDTO detalleDTO = new DetalleCursoDTO(curso);

        // Construir la URI del recurso recién creado
        URI uri = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(curso.getId())
                .toUri();

        // Devolver ResponseEntity.created con URI y DTO
        return ResponseEntity.created(uri).body(detalleDTO);
    }

    @GetMapping("/all")
    @Operation(summary = "Listar todos los cursos con paginación")
    public ResponseEntity<Page<DetalleCursoDTO>> listarCursos(Pageable pageable) {
        // Obtener la página de cursos desde el repositorio
        Page<Curso> paginaCursos = repository.findAll(pageable);

        // Convertir la página de entidades a página de DTOs
        Page<DetalleCursoDTO> paginaDTOs = paginaCursos.map(DetalleCursoDTO::new);

        // Devolver ResponseEntity.ok con la página de DTOs
        return ResponseEntity.ok(paginaDTOs);
    }

    @GetMapping("/activos")
    @Operation(summary = "Listar todos los cursos activos con paginación")
    public ResponseEntity<Page<DetalleCursoDTO>> listarCursosActivos(Pageable pageable) {
        // Obtener página de cursos activos desde el repositorio
        Page<Curso> paginaCursosActivos = repository.findAllByActivoTrue(pageable);

        // Convertir la página de entidades a página de DTOs
        Page<DetalleCursoDTO> paginaDTOs = paginaCursosActivos.map(DetalleCursoDTO::new);

        // Devolver ResponseEntity.ok con la página de DTOs
        return ResponseEntity.ok(paginaDTOs);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener un curso por su ID usando getReferenceById")
    public ResponseEntity<DetalleCursoDTO> obtenerCursoPorId(@PathVariable Long id) {
        // Obtener un proxy de la entidad
        Curso curso = repository.getReferenceById(id);

        // Convertir a DTO
        DetalleCursoDTO detalleDTO = new DetalleCursoDTO(curso);

        // Devolver ResponseEntity.ok con el DTO
        return ResponseEntity.ok(detalleDTO);
    }



    @PutMapping("/{id}")
    @Transactional
    @Operation(summary = "Actualizar un curso existente")
    public ResponseEntity<DetalleCursoDTO> actualizarCurso(
            @PathVariable Long id,
            @RequestBody @Valid ActualizarCursoDTO dto) {

        // Obtener proxy de la entidad
        Curso curso = repository.getReferenceById(id);

        curso.actualizarCurso(dto);

        var datosDelCurso  = new DetalleCursoDTO(
                curso.getId(),
                curso.getName(),
                curso.getCategoria(),
                curso.getActivo()
        );


        // Devolver ResponseEntity.ok con el DTO actualizado
        return ResponseEntity.ok(datosDelCurso);
    }

    @DeleteMapping("/{id}")
    @Transactional
    @Operation(summary = "Eliminar un curso por su ID")
    public ResponseEntity<?> eliminarCurso(@PathVariable Long id) {
        // Obtener proxy del curso
        Curso curso = repository.getReferenceById(id);

        curso.eliminarCurso();

        // Devolver 204 No Content
        return ResponseEntity.noContent().build();
    }


}
