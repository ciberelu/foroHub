package com.forhub.forohub.domain.respuesta;

import com.forhub.forohub.domain.curso.dto.ActualizarCursoDTO;
import com.forhub.forohub.domain.respuesta.dto.ActualizarRespuestaDTO;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "respuestas")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Respuesta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 1000)
    private String mensaje;

    @Column(nullable = false, updatable = false)
    private LocalDateTime fechaCreacion;

    @Column(nullable = false)
    private LocalDateTime ultimaActualizacion;

    @Column(nullable = false)
    private Boolean solucion = false;

    @Column(nullable = false)
    private Boolean borrado = false;

    // Relación con Usuario
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "usuario_id", nullable = false)
    private Usuario usuario;

    // Relación con Topico
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "topico_id", nullable = false)
    private Topico topico;

    //constructor para crear una respuesta a partir de un DTO

    public Respuesta(CrearRespuestaDTO dto, Usuario usuario, Topico topico) {
        this.mensaje = dto.mensaje();
        this.usuario = usuario;
        this.topico = topico;
        this.solucion = false; // por defecto
        this.borrado = false;  // por defecto
        this.fechaCreacion = LocalDateTime.now();
        this.ultimaActualizacion = LocalDateTime.now();
    }

    //actualizar respuesta

    public void actualizarRespuesta(ActualizarRespuestaDTO dto) {
        if (dto.mensaje() != null) {
            this.mensaje = dto.mensaje();
        }
        if (dto.solucion() != null) {
            this.solucion = dto.solucion();
        }
        this.ultimaActualizacion = LocalDateTime.now();
    }

    public void eliminarRespuesta (){
        this.borrado = true;
    }
}
