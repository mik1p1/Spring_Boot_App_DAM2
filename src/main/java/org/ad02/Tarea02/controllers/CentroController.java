package org.ad02.Tarea02.controllers;

import org.ad02.Tarea02.entities.Centro;
import org.ad02.Tarea02.repositories.CentroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@RestController
public class CentroController {


    @Autowired
    CentroRepository centroRepository;


    // ************ LLAMADA A LA API PARA LISTAR CENTROS ************ //

    @GetMapping("/centro")
    public List<Centro> findAllCentro() {

        return centroRepository.findAll();
    }

    // ************ LLAMADA A LA API PARA BUSCAR POR ID ************ //

    @GetMapping("/centro/{centro_id}")
    public Centro findCentro(@PathVariable Long centro_id) {

        return centroRepository.findById(centro_id).orElseThrow(()
                -> new ResponseStatusException(HttpStatus.NOT_FOUND, "No se ha encontrado el centro."));
    }


    // ************ LLAMADA A LA API PARA ACTUALIZAR DATOS DE CENTRO POR ID ************ //
    @PutMapping("/centro/{centro_id}")
    public ResponseEntity<Centro> putCentro(@PathVariable Long centro_id, @RequestBody Centro centroDatos) {

        Centro centro = centroRepository.findById(centro_id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "No se encuentra el centro."));

        // Actualizamos los campos permitidos
        centro.setNombre(centroDatos.getNombre());
        centro.setLocalidad(centroDatos.getLocalidad());

        Centro centroActualizado = centroRepository.save(centro);
        return ResponseEntity.ok(centroActualizado);
    }


    // ************ LLAMADA A LA API PARA BORRAR UN CENTRO ************ //

    @DeleteMapping("/centro/{centro_id}")
    public ResponseEntity<Void> deleteCentro(@PathVariable Long centro_id) {

        Optional<Centro> centroOpt = Optional.ofNullable(centroRepository.findById(centro_id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "No se encuentra el Centro")));

        // Para que las aulas tengan null en su atributo centro, recorremos con un for each

        centroOpt.ifPresent(centro -> centro.getAula().forEach(aula -> aula.setCentro(null)));
        centroRepository.deleteById(centro_id);
        return ResponseEntity.noContent().build();
    }



    // ************ LLAMADA A LA API PARA CREAR UN CENTRO ************ //
    @PostMapping ("/centro")
    public Centro addCentro(@RequestBody Centro centro){
        return centroRepository.save(centro);
    }

}
