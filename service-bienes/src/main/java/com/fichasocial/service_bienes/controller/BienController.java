package com.fichasocial.service_bienes.controller;

import com.fichasocial.service_bienes.model.Bien;
import com.fichasocial.service_bienes.service.BienService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/bienes")
public class BienController {

    private final BienService bienService;

    public BienController(BienService bienService) {
        this.bienService = bienService;
    }

    @GetMapping
    public List<Bien> getAllBienes() {
        return bienService.getAllBienes();
    }

    @PostMapping
    public Bien createBien(@RequestBody Bien bien) {
        return bienService.createBien(bien);
    }
}
