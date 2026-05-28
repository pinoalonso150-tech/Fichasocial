package com.fichasocial.service_defuncion.controller;

import com.fichasocial.service_defuncion.model.Defuncion;
import com.fichasocial.service_defuncion.service.DefuncionService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/defunciones")
public class DefuncionController {

    private final DefuncionService defuncionService;

    public DefuncionController(DefuncionService defuncionService) {
        this.defuncionService = defuncionService;
    }

    @GetMapping
    public List<Defuncion> getAllDefunciones() {
        return defuncionService.getAllDefunciones();
    }

    @PostMapping
    public Defuncion createDefuncion(@RequestBody Defuncion defuncion) {
        return defuncionService.createDefuncion(defuncion);
    }
}
