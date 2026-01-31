package es.cifpcarlos3.tarea3.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Data @AllArgsConstructor @NoArgsConstructor

@Entity // JPA: Indica que esta clase es una tabla de la BD
@Table(name = "autor") // JPA: Nombre de la tabla en BD

public class Autor {

    @Id // JPA: Indica que es la PK
    @GeneratedValue(strategy = GenerationType.IDENTITY) // JPA: Indica que es autogenerado
    private Long id;
    private String nombre;
    private String nacionalidad;
    private LocalDate fechaNacimiento;

    // Relación uno a muchos
    @OneToMany(mappedBy = "autor", cascade = CascadeType.PERSIST)
    @JsonIgnore
    @ToString.Exclude // Evita bucles infinitos al imprimir
    @EqualsAndHashCode.Exclude // Evita bucles al comparar
    private List<Libro> libros = new ArrayList<>();

}
