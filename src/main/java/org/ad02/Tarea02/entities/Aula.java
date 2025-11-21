package org.ad02.Tarea02.entities;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


import java.time.LocalDate;

// Lombok para evitar boilerplate code
@Data
@NoArgsConstructor
@AllArgsConstructor

//JPA, indicamos que Aulas es una entidad
@Entity

public class Aula {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long aula_id;

    private int numeroAula;
    private boolean esAulaOrdenadores;
    private String comentarios;
    private LocalDate fechaAlta;
    private LocalDate fechaModificacion;

    @ManyToOne
    @JoinColumn(name = "centro_id", nullable = true)
    @JsonBackReference
    private Centro centro;

}
