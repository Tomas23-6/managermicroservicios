package com.ps.ganado.repository;

import com.ps.ganado.model.Ganado;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GanadoRepository  extends JpaRepository<Ganado,Integer> {
    boolean existsByDiio(String diio);
}
