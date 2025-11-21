package org.ad02.Tarea02.controllers;

import org.ad02.Tarea02.entities.Aula;
import org.ad02.Tarea02.entities.Centro;
import org.ad02.Tarea02.repositories.AulaRepository;
import org.ad02.Tarea02.repositories.CentroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@RestController
public class AulaController {

    @Autowired
    AulaRepository aulaRepository;

    @Autowired
    CentroRepository centroRepository;


    // ************ LLAMADA A LA API PARA LISTAR TODAS LAS AULAS ************ //
    @GetMapping("/aula")
    public List<Aula> findAllAula() {
        return aulaRepository.findAll();
    }


    // ************ LLAMADA A LA API PARA BORRAR UN AULA DE UN CENTRO ************ //


    @DeleteMapping("/centro/{centro_id}/aula/{aula_id}")
    public ResponseEntity<Void> deleteAula(@PathVariable Long centro_id, @PathVariable Long aula_id) {

        // Buscamos el aula a ver si existe

        Aula aula = aulaRepository.findById(aula_id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Aula no encontrada"));

        // Comprobamos que el aula pertenece al centro que queremos

        if (!aula.getCentro().getCentro_id().equals(centro_id)) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "El aula no pertenece al centro");
        } else {
            aulaRepository.deleteById(aula_id);
        }
        return ResponseEntity.noContent().build();
    }


    // ************ LLAMADA A LA API PARA INSERTAR UN AULA EN UN CENTRO ************ //
    @PostMapping("/centro/{centro_id}/aula")
    public ResponseEntity<Aula> addAula(@PathVariable Long centro_id, @RequestBody Aula aula) {

        Centro centro = centroRepository.findById(centro_id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "No existe el centro con esa id."));

        aula.setCentro(centro);
        aula.setFechaAlta(LocalDate.now());

        Aula aulaGuardada = aulaRepository.save(aula);

        return ResponseEntity.status(HttpStatus.CREATED).body(aulaGuardada);
    }



    // ************ LLAMADA A LA API PARA MODIFICAR UN AULA ************ //
    @PutMapping("/aula/{aula_id}")
    public ResponseEntity<Aula> putAula(@PathVariable Long aula_id, @RequestBody Aula aulaDetalles){

        Aula aula = aulaRepository.findById(aula_id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "No se ha encontrado el aula."));

        // Actualizamos los campos permitidos
        aula.setFechaModificacion(LocalDate.now());
        aula.setNumeroAula(aulaDetalles.getNumeroAula());
        aula.setEsAulaOrdenadores(aulaDetalles.isEsAulaOrdenadores());
        aula.setComentarios(aulaDetalles.getComentarios());

        Aula aulaActualizada = aulaRepository.save(aula);
        return ResponseEntity.ok(aulaActualizada);
    }

    // ************ LLAMADA A LA API PARA BUSCAR UN AULA POR ID ************ //
    @GetMapping("/centro/{centro_id}/aula/{aula_id}")
    public ResponseEntity<Aula> getAulaEnCentro(@PathVariable Long centro_id, @PathVariable Long aula_id) {

        // Verificamos que el centro existe
        Centro centro = centroRepository.findById(centro_id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Centro no encontrado"));

        // Buscamos el aula directamente
        Aula aula = aulaRepository.findById(aula_id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Aula no encontrada"));

        // Verificamos que el aula pertenece al centro
        if (!aula.getCentro().getCentro_id().equals(centro_id)) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "El aula no pertenece a este centro");
        }

        return ResponseEntity.ok(aula);
    }


}
