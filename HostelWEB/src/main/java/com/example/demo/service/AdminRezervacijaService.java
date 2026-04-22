package com.example.demo.service;

import com.example.demo.dto.AdminRezervacijaDTO;
import com.example.demo.dto.RezervacijaFilterDTO;
import com.example.demo.dto.Stranica;
import com.example.demo.repository.RezervacijaRepository;
import com.example.demo.repository.SobaRepository;
import model.Korisnik;
import model.Rezervacija;
import model.Soba;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class AdminRezervacijaService {

    private final RezervacijaRepository rezervacijaRepository;
    private final SobaRepository sobaRepository;
    private final EmailService emailService;

    public AdminRezervacijaService(RezervacijaRepository rezervacijaRepository,
                                   SobaRepository sobaRepository,
                                   EmailService emailService) {
        this.rezervacijaRepository = rezervacijaRepository;
        this.sobaRepository = sobaRepository;
        this.emailService = emailService;
    }

    @Transactional(readOnly = true)
    public Stranica<AdminRezervacijaDTO> getSveRezervacije(RezervacijaFilterDTO filter,
                                                           int strana, int velicina) {
        List<AdminRezervacijaDTO> filtrirane = rezervacijaRepository.findAllByOrderByIdDesc().stream()
                .filter(r -> filter.getStatus() == null || filter.getStatus().isBlank()
                        || r.getStatus().equals(filter.getStatus()))
                .filter(r -> filter.getDatumOd() == null
                        || !toLocalDate(r.getDatumOd()).isBefore(filter.getDatumOd()))
                .filter(r -> filter.getDatumDo() == null
                        || !toLocalDate(r.getDatumDo()).isAfter(filter.getDatumDo()))
                .filter(r -> filter.getSobaId() == null
                        || r.getSoba().getId() == filter.getSobaId())
                .map(this::toDTO)
                .collect(Collectors.toList());

        return new Stranica<>(filtrirane, strana, velicina);
    }

    @Transactional(readOnly = true)
    public List<AdminRezervacijaDTO> getPending() {
        return rezervacijaRepository.findByStatusOrderByDatumOdAsc("PENDING").stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<AdminRezervacijaDTO> getNedavnih5() {
        return rezervacijaRepository.findTop5ByOrderByIdDesc().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Transactional
    public void potvrdi(int id) {
        Rezervacija r = rezervacijaRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Rezervacija nije pronađena."));

        if (!"PENDING".equals(r.getStatus())) {
            throw new IllegalArgumentException("Samo PENDING rezervacije mogu biti potvrđene.");
        }

        r.setStatus("CONFIRMED");

        Soba soba = r.getSoba();
        soba.setStatus("OCCUPIED");
        sobaRepository.save(soba);
        rezervacijaRepository.save(r);

        try {
            Korisnik k = r.getKorisnik();
            emailService.posaljiPotvrdaRezervacije(
                    k.getEmail(), k.getIme(), soba.getBrojSobe(),
                    toLocalDate(r.getDatumOd()), toLocalDate(r.getDatumDo()),
                    r.getUkupnaCena()
            );
        } catch (Exception e) {
            // slanje mejla nije kriticno — ne rollbackujemo transakciju
        }
    }

    @Transactional
    public void odbij(int id) {
        Rezervacija r = rezervacijaRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Rezervacija nije pronađena."));

        if (!"PENDING".equals(r.getStatus())) {
            throw new IllegalArgumentException("Samo PENDING rezervacije mogu biti odbijene.");
        }

        r.setStatus("OTKAZANA");
        rezervacijaRepository.save(r);

        try {
            Korisnik k = r.getKorisnik();
            emailService.posaljiOdbijanjeRezervacije(
                    k.getEmail(), k.getIme(), r.getSoba().getBrojSobe(),
                    toLocalDate(r.getDatumOd()), toLocalDate(r.getDatumDo())
            );
        } catch (Exception e) {
            // slanje mejla nije kriticno
        }
    }

    @Transactional
    public void otkazi(int id) {
        Rezervacija r = rezervacijaRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Rezervacija nije pronađena."));

        if (!"CONFIRMED".equals(r.getStatus())) {
            throw new IllegalArgumentException("Samo CONFIRMED rezervacije mogu biti otkazane.");
        }

        r.setStatus("OTKAZANA");

        Soba soba = r.getSoba();
        soba.setStatus("AVAILABLE");
        sobaRepository.save(soba);
        rezervacijaRepository.save(r);
    }

    public AdminRezervacijaDTO toDTO(Rezervacija r) {
        return new AdminRezervacijaDTO(
                r.getId(),
                r.getKorisnik().getIme(),
                r.getKorisnik().getPrezime(),
                r.getKorisnik().getEmail(),
                r.getSoba().getId(),
                r.getSoba().getBrojSobe(),
                toLocalDate(r.getDatumOd()),
                toLocalDate(r.getDatumDo()),
                r.getUkupnaCena(),
                r.getStatus()
        );
    }

    private LocalDate toLocalDate(java.util.Date d) {
        return new java.sql.Date(d.getTime()).toLocalDate();
    }
}
