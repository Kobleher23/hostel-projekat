package com.example.demo.service;

import com.example.demo.dto.PorukaDTO;
import com.example.demo.repository.KorisnikRepository;
import com.example.demo.repository.PorukaRepository;
import model.Korisnik;
import model.Poruka;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.sql.Timestamp;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class PorukaService {

    private final PorukaRepository porukaRepository;
    private final KorisnikRepository korisnikRepository;

    public PorukaService(PorukaRepository porukaRepository, KorisnikRepository korisnikRepository) {
        this.porukaRepository = porukaRepository;
        this.korisnikRepository = korisnikRepository;
    }

    @Transactional(readOnly = true)
    public List<PorukaDTO> getPoruke(String email) {
        Korisnik k = korisnikRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Korisnik nije pronađen."));
        return porukaRepository.findByKorisnikOrderByVremeAsc(k).stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Transactional
    public void posalji(String email, String tekst) {
        Korisnik k = korisnikRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Korisnik nije pronađen."));
        Poruka p = new Poruka();
        p.setKorisnik(k);
        p.setTekst(tekst);
        p.setPosiljalacTip("KORISNIK");
        p.setVreme(new Timestamp(System.currentTimeMillis()));
        porukaRepository.save(p);
    }

    private PorukaDTO toDTO(Poruka p) {
        return new PorukaDTO(
                p.getId(),
                p.getTekst(),
                p.getVreme(),
                p.getPosiljalacTip(),
                p.getKorisnik().getIme(),
                p.getKorisnik().getPrezime(),
                p.getKorisnik().getEmail()
        );
    }
}
