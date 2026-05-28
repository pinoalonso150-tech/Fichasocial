package com.fichasocial.service_personas.repository;

import com.fichasocial.service_personas.model.PersonaFallecida;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PersonaFallecidaRepository extends JpaRepository<PersonaFallecida, Long> {
}
