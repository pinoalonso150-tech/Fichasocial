package com.fichasocial.service_defuncion.service;

import com.fichasocial.service_defuncion.model.Defuncion;
import com.fichasocial.service_defuncion.repository.DefuncionRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DefuncionService {

    private final DefuncionRepository defuncionRepository;

    public DefuncionService(DefuncionRepository defuncionRepository) {
        this.defuncionRepository = defuncionRepository;
    }

    public List<Defuncion> getAllDefunciones() {
        return defuncionRepository.findAll();
    }

    public Defuncion createDefuncion(Defuncion defuncion) {
        return defuncionRepository.save(defuncion);
    }
}
