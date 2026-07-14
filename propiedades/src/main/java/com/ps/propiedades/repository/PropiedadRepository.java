package com.ps.propiedades.repository;

import com.ps.propiedades.model.Propiedad;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PropiedadRepository extends JpaRepository<Propiedad, Integer> {
    boolean existsByRolAvaluo(String rolAvaluo);
}
