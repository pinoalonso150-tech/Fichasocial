package com.fichasocial.service_acceso.repository;

import com.fichasocial.service_acceso.model.Acceso;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AccesoRepository extends JpaRepository<Acceso, Long> {
}
