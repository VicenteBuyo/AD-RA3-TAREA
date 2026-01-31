package es.cifpcarlos3.tarea3.repositories;

import es.cifpcarlos3.tarea3.entities.Libro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LibroRepository extends JpaRepository<Libro, Long> {
}
