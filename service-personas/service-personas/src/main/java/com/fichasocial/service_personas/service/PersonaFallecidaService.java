package com.fichasocial.service_personas.service;

import com.fichasocial.service_personas.model.PersonaFallecida;
import com.fichasocial.service_personas.repository.PersonaFallecidaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PersonaFallecidaService {

    private final PersonaFallecidaRepository personaFallecidaRepository;

    public PersonaFallecidaService(PersonaFallecidaRepository personaFallecidaRepository) {
        this.personaFallecidaRepository = personaFallecidaRepository;
    }

    public List<PersonaFallecida> getAllPersonas() {
        return personaFallecidaRepository.findAll();
    }

    public PersonaFallecida createPersona(PersonaFallecida personaFallecida) {
        return personaFallecidaRepository.save(personaFallecida);
    }
}
