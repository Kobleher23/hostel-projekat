package com.example.demo.service;

import com.example.demo.dto.SobaFormDTO;
import com.example.demo.repository.AmenityRepository;
import com.example.demo.repository.RezervacijaRepository;
import com.example.demo.repository.SobaRepository;
import com.example.demo.repository.TipSobeRepository;
import model.Amenity;
import model.Soba;
import model.TipSobe;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class AdminSobaService {

    private final SobaRepository sobaRepository;
    private final TipSobeRepository tipSobeRepository;
    private final AmenityRepository amenityRepository;
    private final RezervacijaRepository rezervacijaRepository;

    public AdminSobaService(SobaRepository sobaRepository,
                            TipSobeRepository tipSobeRepository,
                            AmenityRepository amenityRepository,
                            RezervacijaRepository rezervacijaRepository) {
        this.sobaRepository = sobaRepository;
        this.tipSobeRepository = tipSobeRepository;
        this.amenityRepository = amenityRepository;
        this.rezervacijaRepository = rezervacijaRepository;
    }

    @Transactional(readOnly = true)
    public SobaFormDTO getSobaFormDTO(int id) {
        Soba soba = sobaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Soba nije pronađena."));

        SobaFormDTO forma = new SobaFormDTO();
        forma.setBrojSobe(soba.getBrojSobe());
        forma.setKapacitet(soba.getKapacitet());
        forma.setCenaPoNoci(soba.getCenaPoNoci());
        forma.setOpis(soba.getOpis());
        forma.setStatus(soba.getStatus());
        forma.setTipSobeId(soba.getTipSobe() != null ? soba.getTipSobe().getId() : 0);

        List<Integer> amenityIds = soba.getAmenities() == null ? new ArrayList<>() :
                soba.getAmenities().stream().map(Amenity::getId).collect(Collectors.toList());
        forma.setAmenityIds(amenityIds);

        return forma;
    }

    @Transactional
    public void sacuvajNovu(SobaFormDTO forma) {
        Soba soba = new Soba();
        popuniSobu(soba, forma);
        sobaRepository.save(soba);
    }

    @Transactional
    public void izmeni(int id, SobaFormDTO forma) {
        Soba soba = sobaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Soba nije pronađena."));
        popuniSobu(soba, forma);
        sobaRepository.save(soba);
    }

    @Transactional
    public void obrisi(int id) {
        if (rezervacijaRepository.countAktivnihZaSobu(id) > 0) {
            throw new IllegalArgumentException("Ne možete obrisati sobu koja ima aktivne rezervacije.");
        }
        sobaRepository.deleteById(id);
    }

    private void popuniSobu(Soba soba, SobaFormDTO forma) {
        soba.setBrojSobe(forma.getBrojSobe());
        soba.setKapacitet(forma.getKapacitet());
        soba.setCenaPoNoci(forma.getCenaPoNoci());
        soba.setOpis(forma.getOpis());
        soba.setStatus(forma.getStatus());

        TipSobe tip = tipSobeRepository.findById(forma.getTipSobeId())
                .orElseThrow(() -> new RuntimeException("Tip sobe nije pronađen."));
        soba.setTipSobe(tip);

        List<Amenity> amenities = forma.getAmenityIds() != null && !forma.getAmenityIds().isEmpty()
                ? amenityRepository.findAllById(forma.getAmenityIds())
                : new ArrayList<>();
        soba.setAmenities(amenities);
    }
}
