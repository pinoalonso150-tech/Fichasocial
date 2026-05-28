package com.fichasocial.service_personas.controller;

import com.fichasocial.service_personas.model.PersonaFallecida;
import com.fichasocial.service_personas.service.PersonaFallecidaService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/personas")
public class PersonaFallecidaController {

    private final PersonaFallecidaService personaFallecidaService;

    public PersonaFallecidaController(PersonaFallecidaService personaFallecidaService) {
        this.personaFallecidaService = personaFallecidaService;
    }

    @GetMapping
    public List<PersonaFallecida> getAllPersonas() {
        return personaFallecidaService.getAllPersonas();
    }

    @PostMapping
    public PersonaFallecida createPersona(@RequestBody PersonaFallecida personaFallecida) {
        return personaFallecidaService.createPersona(personaFallecida);
    }
}
