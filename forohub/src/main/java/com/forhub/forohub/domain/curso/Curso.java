package com.forhub.forohub.domain.curso;
import com.forhub.forohub.domain.curso.dto.ActualizarCursoDTO;
import com.forhub.forohub.domain.curso.dto.CrearCursoDTO;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "cursos")
@Data               // Genera getters, setters, toString, equals y hashCode
@NoArgsConstructor  // Constructor vacío
@AllArgsConstructor // Constructor con todos los argumentos
@Builder            // Builder pattern
public class Curso {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String name;

    @Enumerated(EnumType.STRING) // Guardará el nombre del enum en la BD
    @Column(nullable = false, length = 50)
    private Categoria categoria;

    @Column(nullable = false)
    private Boolean activo;

    //constructor para crear un curso a partir de un DTO

    public Curso(CrearCursoDTO dto) {
        this.name = dto.name();
        this.categoria = dto.categoria();
        this.activo = true; // siempre que se cree un curso sera en estado activo true
    }

    //metodo para actualizar los datos de un curso

    public void actualizarCurso(ActualizarCursoDTO dto) {

        if (dto.name() != null) {
            this.name = dto.name();
        }
        if (dto.categoria() != null) {
            this.categoria = dto.categoria();
        }
        if (dto.activo() != null) {
            this.activo = dto.activo();
        }

    }

    // metodo para eliminar un curso cambiando el estado a inactivo

    public void eliminarCurso(){
        this.activo = false;
    }

}

