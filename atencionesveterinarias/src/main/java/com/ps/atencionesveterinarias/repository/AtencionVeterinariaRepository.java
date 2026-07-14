package com.ps.atencionesveterinarias.repository;

import com.ps.atencionesveterinarias.model.AtencionVeterinaria;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AtencionVeterinariaRepository extends JpaRepository<AtencionVeterinaria,Integer> {


}
