package org.ad02.Tarea02.entities;


import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.ArrayList;
import java.util.List;


// Lombok para evitar boilerplate code
@Data
@NoArgsConstructor
@AllArgsConstructor

// JPA, entidad
@Entity
public class Centro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long centro_id;

    private String nombre;

    private String localidad;

    @OneToMany(mappedBy = "centro", cascade = {CascadeType.PERSIST, CascadeType.MERGE}, orphanRemoval = false)
    @JsonManagedReference

    private List<Aula> aula = new ArrayList<>();


}
