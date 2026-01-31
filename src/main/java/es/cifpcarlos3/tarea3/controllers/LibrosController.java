package es.cifpcarlos3.tarea3.controllers;

import es.cifpcarlos3.tarea3.entities.Autor;
import es.cifpcarlos3.tarea3.entities.Libro;
import es.cifpcarlos3.tarea3.repositories.AutorRepository;
import es.cifpcarlos3.tarea3.repositories.LibroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/libros")
public class LibrosController {

    @Autowired
    private LibroRepository libroRepository;

    @Autowired
    private AutorRepository autorRepository;

    // GET /libros -> Lista completa de libros
    @GetMapping
    public ResponseEntity<List<Libro>> listarTodos() {
        // Obtenemos toda la lista de libros
        List<Libro> libros = libroRepository.findAll();
        return ResponseEntity.ok(libros); // 200: OK
    }

    // POST /libros -> Registrar un nuevo libro asociado a un autor
    @PostMapping
    public ResponseEntity<Libro> registrarLibro(@RequestBody Libro nuevoLibro) {

        // Comprobamos si el nuevo libro tiene campo autor, o si tiene al menos ID
        if (nuevoLibro.getAutor() == null || nuevoLibro.getAutor().getId() == null) {
            return ResponseEntity.badRequest().build(); // 400: BAD REQUEST
        }
        // Buscamos el autor por el ID
        Autor autor = autorRepository.findById(nuevoLibro.getAutor().getId()).orElse(null);

        if (autor == null) { // Si no existe el autor...
            return ResponseEntity.notFound().build(); // 4040: NOT FOUND
        }
        // Establecemos el autor para el libro a registrar
        nuevoLibro.setAutor(autor);
        // Guardamos el nuevo libro
        Libro libro = libroRepository.save(nuevoLibro);
        return ResponseEntity.status(HttpStatus.CREATED).body(libro); // 201: CREATED

    }

    // PUT /libros/{id} -> Modificar datos de un libro
    @PutMapping("/{id}")
    public ResponseEntity<Libro> modificarLibro(@PathVariable Long id, @RequestBody Libro datosNuevos) {
        // Buscamos el libro por ID
        Libro libro = libroRepository.findById(id).orElse(null);

        if (libro == null) { // Si no existe el libro...
            return ResponseEntity.notFound().build(); // 404: NOT FOUND
        }
        // Comprobamos si el libro a modificar tiene autor, o ID de autor
        if (datosNuevos.getAutor() == null || datosNuevos.getAutor().getId() == null) {
            return ResponseEntity.badRequest().build(); // 400: BAD REQUEST
        }

        // Buscamos al autor por ID
        Autor autor = autorRepository.findById(datosNuevos.getAutor().getId()).orElse(null);

        if (autor != null) { // Si existe...

            // Actualizamos los datos del libro
            libro.setTitulo(datosNuevos.getTitulo());
            libro.setAnioPublicacion(datosNuevos.getAnioPublicacion());
            libro.setGenero(datosNuevos.getGenero());
            libro.setNumPaginas(datosNuevos.getNumPaginas());
            libro.setAutor(autor);

            // Guardamos el libro
            libroRepository.save(libro);
            return ResponseEntity.ok(libro); // 200: OK
        }
        return ResponseEntity.notFound().build(); // 404: NOT FOUND
    }

    // DELETE /libros/{id} -> Dar de baja un libro
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarLibro(@PathVariable Long id) {
        // Buscamos el libro por ID
        Libro libro = libroRepository.findById(id).orElse(null);

        if (libro != null) { // Si existe...
            // Borramos el libro
            libroRepository.delete(libro);
            return ResponseEntity.noContent().build(); // 204: NO CONTENT
        }
        return ResponseEntity.notFound().build(); // 404: NOT FOUND
    }

    // DELETE /libros/autor/{idAut} -> Eliminar los libros de un autor
    @DeleteMapping("/autor/{idAut}")
    public ResponseEntity<Void> eliminarLibrosAutor(@PathVariable Long idAut) {

        // Buscamos al autor por ID
        Autor autor = autorRepository.findById(idAut).orElse(null);

        if (autor == null) { // Si el autor no existe...
            return ResponseEntity.notFound().build(); // 404: NOT FOUND
        }

        // Buscamos la lista de libros registrados
        List<Libro> libros = libroRepository.findAll();

        // Para cada libro de la lista...
        for (Libro libro : libros) {
            if (libro.getAutor().getId().equals(idAut)) { // Si el libro es del autor...
                libroRepository.delete(libro); // Borramos el libro
            }
        }

        return ResponseEntity.noContent().build(); // 204: NO CONTENT
    }

}
