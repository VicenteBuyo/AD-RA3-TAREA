package es.cifpcarlos3.tarea3.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data @NoArgsConstructor @AllArgsConstructor

@Entity // JPA: Indica que esta clase es una tabla de la BD
@Table(name = "libro") // JPA: Nombre de la tabla en BD

public class Libro {
    @Id // JPA: Indica que es la PK
    @GeneratedValue(strategy = GenerationType.IDENTITY) // JPA: Autogenerado
    private Long id;
    private String titulo;
    private LocalDate anioPublicacion;
    private String genero;
    private int numPaginas;

    // Relación muchos a uno
    @ManyToOne
    @JoinColumn(name = "autor_id")
    private Autor autor;
}
