package com.fichasocial.service_defuncion.repository;

import com.fichasocial.service_defuncion.model.Defuncion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DefuncionRepository extends JpaRepository<Defuncion, Long> {
}
