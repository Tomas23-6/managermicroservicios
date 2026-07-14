package com.ps.citasveterinarias.repository;

import com.ps.citasveterinarias.model.CitaVeterinaria;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CitaVeterinariaRepository extends JpaRepository<CitaVeterinaria,Integer> {
}
