package com.fichasocial.service_finanzas.repository;

import com.fichasocial.service_finanzas.model.Finanza;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FinanzaRepository extends JpaRepository<Finanza, Long> {
}
