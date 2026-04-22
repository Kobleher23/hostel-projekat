package com.example.demo.service;

import com.example.demo.dto.SobaDTO;
import com.example.demo.dto.Stranica;
import com.example.demo.repository.RecenzijaRepository;
import com.example.demo.repository.SobaRepository;
import model.Amenity;
import model.SlikaSobe;
import model.Soba;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class SobaService {

    private final SobaRepository sobaRepository;
    private final RecenzijaRepository recenzijaRepository;

    public SobaService(SobaRepository sobaRepository, RecenzijaRepository recenzijaRepository) {
        this.sobaRepository = sobaRepository;
        this.recenzijaRepository = recenzijaRepository;
    }

    @Transactional(readOnly = true)
    public SobaDTO getSobaById(int id) {
        Soba soba = sobaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Soba sa id=" + id + " nije pronađena."));
        return toDTO(soba);
    }

    @Transactional(readOnly = true)
    public List<SobaDTO> getSveSobe() {
        return sobaRepository.findAll().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public Stranica<SobaDTO> getSobeStranica(int strana, int velicina) {
        List<SobaDTO> sve = getSveSobe();
        return new Stranica<>(sve, strana, velicina);
    }

    private SobaDTO toDTO(Soba soba) {
        String tipNaziv = (soba.getTipSobe() != null) ? soba.getTipSobe().getNaziv() : "—";

        List<String> ameniti = soba.getAmenities() == null ? List.of() :
                soba.getAmenities().stream()
                        .map(Amenity::getNaziv)
                        .collect(Collectors.toList());

        List<String> slike = soba.getSlikaSobes() == null ? List.of() :
                soba.getSlikaSobes().stream()
                        .map(SlikaSobe::getUrl)
                        .collect(Collectors.toList());

        Double prosecnaOcena = recenzijaRepository.prosecnaOcenaZaSobu(soba.getId());

        return new SobaDTO(
                soba.getId(),
                soba.getBrojSobe(),
                soba.getKapacitet(),
                soba.getCenaPoNoci(),
                soba.getOpis(),
                soba.getStatus(),
                tipNaziv,
                ameniti,
                slike,
                prosecnaOcena
        );
    }
}
