package org.ad02.Tarea02.repositories;

import org.ad02.Tarea02.entities.Centro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


// Repositorio, equivalente a Lombok pero para sql/java

@Repository
public interface CentroRepository extends JpaRepository<Centro, Long> {



}
