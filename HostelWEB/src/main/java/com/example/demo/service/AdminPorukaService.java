package com.example.demo.service;

import com.example.demo.dto.PorukaDTO;
import com.example.demo.repository.KorisnikRepository;
import com.example.demo.repository.PorukaRepository;
import model.Korisnik;
import model.Poruka;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.sql.Timestamp;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class AdminPorukaService {

    private final PorukaRepository porukaRepository;
    private final KorisnikRepository korisnikRepository;

    public AdminPorukaService(PorukaRepository porukaRepository,
                               KorisnikRepository korisnikRepository) {
        this.porukaRepository = porukaRepository;
        this.korisnikRepository = korisnikRepository;
    }

    @Transactional(readOnly = true)
    public List<PorukaDTO> getSvePoruke() {
        return porukaRepository.findAllByOrderByVremeDesc().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<PorukaDTO> getNedavnih5() {
        return porukaRepository.findTop5ByOrderByVremeDesc().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public Map<String, List<PorukaDTO>> getRazgovoriPoKorisniku() {
        List<Korisnik> korisnici = porukaRepository.findDistinctKorisnici();
        Map<String, List<PorukaDTO>> mapa = new LinkedHashMap<>();
        for (Korisnik k : korisnici) {
            List<PorukaDTO> poruke = porukaRepository
                    .findByKorisnikOrderByVremeAsc(k).stream()
                    .map(this::toDTO)
                    .collect(Collectors.toList());
            String kljuc = k.getId() + ";" + k.getIme() + " " + k.getPrezime() + ";" + k.getEmail();
            mapa.put(kljuc, poruke);
        }
        return mapa;
    }

    @Transactional(readOnly = true)
    public List<PorukaDTO> getRazgovorZaKorisnika(int korisnikId) {
        return porukaRepository.findByKorisnikIdOrderByVremeAsc(korisnikId).stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Transactional
    public void odgovori(int korisnikId, String tekst) {
        Korisnik k = korisnikRepository.findById(korisnikId)
                .orElseThrow(() -> new RuntimeException("Korisnik nije pronađen."));
        Poruka p = new Poruka();
        p.setKorisnik(k);
        p.setTekst(tekst);
        p.setPosiljalacTip("ADMIN");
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
