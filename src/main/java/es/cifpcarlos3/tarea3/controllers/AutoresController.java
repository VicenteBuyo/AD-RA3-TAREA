package es.cifpcarlos3.tarea3.controllers;

import es.cifpcarlos3.tarea3.entities.Autor;
import es.cifpcarlos3.tarea3.repositories.AutorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/autores")
public class AutoresController {
    @Autowired
    private AutorRepository autorRepository;

    // GET /autores -> Lista completa de autores en BD
    @GetMapping
    public ResponseEntity<List<Autor>> listarAutores() {
        // Obtenemos toda la lista de autores
        List<Autor> autores = autorRepository.findAll();
        return ResponseEntity.ok(autores); // 200: OK
    }

    // POST /autores -> Registrar un nuevo autor
    @PostMapping
    public ResponseEntity<Autor> registrarAutor(@RequestBody Autor nuevoAutor) {
        // Registramos al autor
        Autor autor =  autorRepository.save(nuevoAutor);
        return ResponseEntity.status(HttpStatus.CREATED).body(autor); // 201: CREADO
    }

    // PUT /autores/{id} -> Modificar un autor
    @PutMapping("/{id}")
    public ResponseEntity<Autor> modificarAutor(@PathVariable Long id, @RequestBody Autor datosNuevos) {
        // Obtenemos el autor buscando por ID
        Autor autorAntiguo = autorRepository.findById(id).orElse(null);
        if (autorAntiguo != null) { // Si existe el autor...

            // Actualizamos sus campos
            autorAntiguo.setNombre(datosNuevos.getNombre());
            autorAntiguo.setNacionalidad(datosNuevos.getNacionalidad());
            autorAntiguo.setFechaNacimiento(datosNuevos.getFechaNacimiento());
            // Guardamos el autor
            autorRepository.save(autorAntiguo);
            return ResponseEntity.ok(autorAntiguo); // 200: OK
        }
        return ResponseEntity.notFound().build(); // 404: NOT FOUND
    }

    // DELETE /autores/{id} -> Eliminar un autor SOLO si no tiene libros asociados
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarAutor(@PathVariable Long id) {
        // Obtenemos el autor buscando por ID
        Autor autor = autorRepository.findById(id).orElse(null);

        if (autor != null) { //  Si existe el autor...
            // Comprobamos si su lista de libros está vacía...
            if (!autor.getLibros().isEmpty()){
                // Si no lo está...
                return ResponseEntity.status(HttpStatus.CONFLICT).build(); // 409: CONFLICT
            }
            // Borramos el autor
            autorRepository.deleteById(id);
            return ResponseEntity.noContent().build(); // 204: NO CONTENT
        }
        return ResponseEntity.notFound().build(); // 404: NOT FOUND
    }
}
