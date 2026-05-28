package com.fichasocial.service_acceso.controller;

import com.fichasocial.service_acceso.model.Acceso;
import com.fichasocial.service_acceso.service.AccesoService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/accesos")
public class AccesoController {

    private final AccesoService accesoService;

    public AccesoController(AccesoService accesoService) {
        this.accesoService = accesoService;
    }

    @GetMapping
    public List<Acceso> getAllAccesos() {
        return accesoService.getAllAccesos();
    }

    @PostMapping
    public Acceso createAcceso(@RequestBody Acceso acceso) {
        return accesoService.createAcceso(acceso);
    }
}
