package com.example.demo.service;

import com.example.demo.dto.RecenzijaDTO;
import com.example.demo.repository.RecenzijaRepository;
import com.example.demo.repository.RezervacijaRepository;
import model.Recenzija;
import model.Rezervacija;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.sql.Timestamp;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class RecenzijaService {

    private final RecenzijaRepository recenzijaRepository;
    private final RezervacijaRepository rezervacijaRepository;

    public RecenzijaService(RecenzijaRepository recenzijaRepository,
                             RezervacijaRepository rezervacijaRepository) {
        this.recenzijaRepository = recenzijaRepository;
        this.rezervacijaRepository = rezervacijaRepository;
    }

    @Transactional
    public void dodajRecenziju(int rezervacijaId, int ocena, String komentar, String email) {
        Rezervacija rez = rezervacijaRepository.findById(rezervacijaId)
                .orElseThrow(() -> new IllegalArgumentException("Rezervacija nije pronađena."));

        if (!rez.getKorisnik().getEmail().equals(email)) {
            throw new IllegalArgumentException("Nemate dozvolu za ovu rezervaciju.");
        }

        if (!"CONFIRMED".equals(rez.getStatus())) {
            throw new IllegalArgumentException("Recenzija je moguća samo za potvrđene rezervacije.");
        }

        if (recenzijaRepository.existsByRezervacija_Id(rezervacijaId)) {
            throw new IllegalArgumentException("Recenzija za ovu rezervaciju već postoji.");
        }

        if (ocena < 1 || ocena > 5) {
            throw new IllegalArgumentException("Ocena mora biti između 1 i 5.");
        }

        Recenzija r = new Recenzija();
        r.setRezervacija(rez);
        r.setOcena(ocena);
        r.setKomentar(komentar == null ? "" : komentar.trim());
        r.setVreme(new Timestamp(System.currentTimeMillis()));
        recenzijaRepository.save(r);
    }

    @Transactional(readOnly = true)
    public boolean daLiPostojiRecenzija(int rezervacijaId) {
        return recenzijaRepository.existsByRezervacija_Id(rezervacijaId);
    }

    @Transactional(readOnly = true)
    public List<RecenzijaDTO> getRecenzijeZaSobu(int sobaId) {
        return recenzijaRepository.findByRezervacija_Soba_IdOrderByVremeDesc(sobaId)
                .stream()
                .map(r -> toDTO(r, null))
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<RecenzijaDTO> getSveRecenzijeZaAdmin() {
        return recenzijaRepository.findAll().stream()
                .map(r -> toDTO(r, r.getRezervacija().getSoba().getBrojSobe()))
                .collect(Collectors.toList());
    }

    private RecenzijaDTO toDTO(Recenzija r, String sobaBrojSobe) {
        return new RecenzijaDTO(
                r.getId(),
                r.getKomentar(),
                r.getOcena(),
                r.getVreme(),
                r.getRezervacija().getKorisnik().getIme(),
                r.getRezervacija().getKorisnik().getPrezime(),
                sobaBrojSobe
        );
    }
}
