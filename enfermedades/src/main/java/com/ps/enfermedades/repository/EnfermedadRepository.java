package com.ps.enfermedades.repository;

import com.ps.enfermedades.model.Enfermedad;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EnfermedadRepository extends JpaRepository<Enfermedad,Integer> {
    boolean existsByNombre(String nombre);
}
