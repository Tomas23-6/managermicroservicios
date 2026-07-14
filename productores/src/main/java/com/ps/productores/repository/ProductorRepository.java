package com.ps.productores.repository;

import com.ps.productores.model.Productor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ProductorRepository extends JpaRepository<Productor, Integer> {
    boolean existsByRut(String rut);
    Optional<Productor> findByRut(String Rut);
}
