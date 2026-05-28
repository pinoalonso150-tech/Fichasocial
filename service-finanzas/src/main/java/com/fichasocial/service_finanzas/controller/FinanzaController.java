package com.fichasocial.service_finanzas.controller;

import com.fichasocial.service_finanzas.model.Finanza;
import com.fichasocial.service_finanzas.service.FinanzaService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/finanzas")
public class FinanzaController {

    private final FinanzaService finanzaService;

    public FinanzaController(FinanzaService finanzaService) {
        this.finanzaService = finanzaService;
    }

    @GetMapping
    public List<Finanza> getAllFinanzas() {
        return finanzaService.getAllFinanzas();
    }

    @PostMapping
    public Finanza createFinanza(@RequestBody Finanza finanza) {
        return finanzaService.createFinanza(finanza);
    }
}
