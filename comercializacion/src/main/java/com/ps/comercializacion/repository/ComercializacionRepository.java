package com.ps.comercializacion.repository;

import com.ps.comercializacion.model.Comercializacion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ComercializacionRepository extends JpaRepository<Comercializacion,Integer> {
    boolean existsByCodigoTransaccion(String codigoTransaccion);

}
