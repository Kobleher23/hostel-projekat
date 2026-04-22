package com.example.demo.service;

import com.example.demo.dto.TipSobeDTO;
import com.example.demo.repository.TipSobeRepository;
import model.TipSobe;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AdminTipSobeService {

    private final TipSobeRepository tipSobeRepository;

    public AdminTipSobeService(TipSobeRepository tipSobeRepository) {
        this.tipSobeRepository = tipSobeRepository;
    }

    @Transactional(readOnly = true)
    public List<TipSobeDTO> getSveTipove() {
        return tipSobeRepository.findAll().stream()
                .map(t -> new TipSobeDTO(t.getId(), t.getNaziv()))
                .collect(Collectors.toList());
    }

    @Transactional
    public void dodaj(String naziv) {
        TipSobe tip = new TipSobe();
        tip.setNaziv(naziv);
        tipSobeRepository.save(tip);
    }

    @Transactional
    public void izmeni(int id, String naziv) {
        TipSobe tip = tipSobeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tip sobe nije pronađen."));
        tip.setNaziv(naziv);
        tipSobeRepository.save(tip);
    }

    @Transactional
    public void obrisi(int id) {
        tipSobeRepository.deleteById(id);
    }
}
