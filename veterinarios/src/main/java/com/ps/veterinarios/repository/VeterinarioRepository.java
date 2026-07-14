package com.ps.veterinarios.repository;

import com.ps.veterinarios.model.Veterinario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface VeterinarioRepository extends JpaRepository<Veterinario,Integer> {
    boolean existsByLicenciaProfesional(String licenciaProfesional);
}
