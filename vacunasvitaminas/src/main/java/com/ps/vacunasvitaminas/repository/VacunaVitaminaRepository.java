package com.ps.vacunasvitaminas.repository;

import com.ps.vacunasvitaminas.model.VacunaVitamina;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface VacunaVitaminaRepository extends JpaRepository<VacunaVitamina,Integer> {
    boolean existsByNombre(String nombre);
}
