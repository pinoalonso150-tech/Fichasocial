package com.fichasocial.service_bienes.service;

import com.fichasocial.service_bienes.model.Bien;
import com.fichasocial.service_bienes.repository.BienRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BienService {

    private final BienRepository bienRepository;

    public BienService(BienRepository bienRepository) {
        this.bienRepository = bienRepository;
    }

    public List<Bien> getAllBienes() {
        return bienRepository.findAll();
    }

    public Bien createBien(Bien bien) {
        return bienRepository.save(bien);
    }
}
