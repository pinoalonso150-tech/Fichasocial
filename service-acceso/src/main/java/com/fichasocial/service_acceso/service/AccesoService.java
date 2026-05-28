package com.fichasocial.service_acceso.service;

import com.fichasocial.service_acceso.model.Acceso;
import com.fichasocial.service_acceso.repository.AccesoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AccesoService {

    private final AccesoRepository accesoRepository;

    public AccesoService(AccesoRepository accesoRepository) {
        this.accesoRepository = accesoRepository;
    }

    public List<Acceso> getAllAccesos() {
        return accesoRepository.findAll();
    }

    public Acceso createAcceso(Acceso acceso) {
        return accesoRepository.save(acceso);
    }
}
