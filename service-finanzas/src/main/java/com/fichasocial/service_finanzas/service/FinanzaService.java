package com.fichasocial.service_finanzas.service;

import com.fichasocial.service_finanzas.model.Finanza;
import com.fichasocial.service_finanzas.repository.FinanzaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FinanzaService {

    private final FinanzaRepository finanzaRepository;

    public FinanzaService(FinanzaRepository finanzaRepository) {
        this.finanzaRepository = finanzaRepository;
    }

    public List<Finanza> getAllFinanzas() {
        return finanzaRepository.findAll();
    }

    public Finanza createFinanza(Finanza finanza) {
        return finanzaRepository.save(finanza);
    }
}
