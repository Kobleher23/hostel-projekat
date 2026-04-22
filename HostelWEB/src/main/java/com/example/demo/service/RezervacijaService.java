package com.example.demo.service;

import com.example.demo.dto.MojaRezervacijaDTO;
import com.example.demo.dto.RezervacijaDTO;
import com.example.demo.repository.KorisnikRepository;
import com.example.demo.repository.RecenzijaRepository;
import com.example.demo.repository.RezervacijaRepository;
import com.example.demo.repository.SobaRepository;
import model.Korisnik;
import model.Rezervacija;
import model.Soba;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.temporal.ChronoUnit;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class RezervacijaService {

    private final RezervacijaRepository rezervacijaRepository;
    private final SobaRepository sobaRepository;
    private final KorisnikRepository korisnikRepository;
    private final RecenzijaRepository recenzijaRepository;

    public RezervacijaService(RezervacijaRepository rezervacijaRepository,
                              SobaRepository sobaRepository,
                              KorisnikRepository korisnikRepository,
                              RecenzijaRepository recenzijaRepository) {
        this.rezervacijaRepository = rezervacijaRepository;
        this.sobaRepository = sobaRepository;
        this.korisnikRepository = korisnikRepository;
        this.recenzijaRepository = recenzijaRepository;
    }

    @Transactional
    public RezervacijaDTO kreirajRezervaciju(String emailKorisnika, int sobaId,
                                              LocalDate datumOd, LocalDate datumDo) {

        if (!datumOd.isBefore(datumDo)) {
            throw new IllegalArgumentException("Datum dolaska mora biti pre datuma odlaska.");
        }

        if (datumOd.isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("Datum dolaska ne može biti u prošlosti.");
        }

        Soba soba = sobaRepository.findById(sobaId)
                .orElseThrow(() -> new IllegalArgumentException("Soba nije pronađena."));

        if ("MAINTENANCE".equals(soba.getStatus())) {
            throw new IllegalArgumentException("Soba je trenutno van upotrebe.");
        }

        Date od  = toDate(datumOd);
        Date doo = toDate(datumDo);

        List<Rezervacija> preklapanja = rezervacijaRepository.findOverlapping(sobaId, od, doo);
        if (!preklapanja.isEmpty()) {
            throw new IllegalArgumentException("Soba nije dostupna za odabrani period.");
        }

        long brNoci = ChronoUnit.DAYS.between(datumOd, datumDo);
        BigDecimal ukupnaCena = soba.getCenaPoNoci().multiply(BigDecimal.valueOf(brNoci));

        Korisnik korisnik = korisnikRepository.findByEmail(emailKorisnika)
                .orElseThrow(() -> new IllegalArgumentException("Korisnik nije pronađen."));

        Rezervacija r = new Rezervacija();
        r.setSoba(soba);
        r.setKorisnik(korisnik);
        r.setDatumOd(od);
        r.setDatumDo(doo);
        r.setUkupnaCena(ukupnaCena);
        r.setStatus("PENDING");

        Rezervacija sacuvana = rezervacijaRepository.save(r);
        return toDTO(sacuvana);
    }

    @Transactional(readOnly = true)
    public Set<LocalDate> getZauzeteDatumi(int sobaId) {
        List<Rezervacija> rezervacije = rezervacijaRepository.findAktivneZaSobu(sobaId);
        Set<LocalDate> zauzeti = new HashSet<>();
        for (Rezervacija r : rezervacije) {
            LocalDate start = toLocalDate(r.getDatumOd());
            LocalDate end   = toLocalDate(r.getDatumDo());
            LocalDate cur   = start;
            while (!cur.isAfter(end)) {
                zauzeti.add(cur);
                cur = cur.plusDays(1);
            }
        }
        return zauzeti;
    }

    @Transactional(readOnly = true)
    public List<MojaRezervacijaDTO> getMojeAktivneRezervacije(String email) {
        Date danas = toDate(LocalDate.now());
        return rezervacijaRepository.findMojeAktivne(email, danas)
                .stream()
                .map(r -> toMojaDTO(r, recenzijaRepository.existsByRezervacija_Id(r.getId())))
                .collect(Collectors.toList());
    }

    private MojaRezervacijaDTO toMojaDTO(Rezervacija r, boolean imaRecenziju) {
        return new MojaRezervacijaDTO(
                r.getId(),
                toLocalDate(r.getDatumOd()),
                toLocalDate(r.getDatumDo()),
                r.getUkupnaCena(),
                r.getStatus(),
                r.getSoba().getId(),
                r.getSoba().getBrojSobe(),
                imaRecenziju
        );
    }

    private RezervacijaDTO toDTO(Rezervacija r) {
        LocalDate od  = toLocalDate(r.getDatumOd());
        LocalDate doo = toLocalDate(r.getDatumDo());

        return new RezervacijaDTO(
                r.getId(),
                od,
                doo,
                r.getStatus(),
                r.getUkupnaCena(),
                r.getSoba().getId(),
                r.getSoba().getBrojSobe(),
                r.getKorisnik().getIme(),
                r.getKorisnik().getPrezime(),
                r.getKorisnik().getEmail()
        );
    }

    private Date toDate(LocalDate ld) {
        return Date.from(ld.atStartOfDay(ZoneId.systemDefault()).toInstant());
    }

    private LocalDate toLocalDate(Date d) {
        return new java.sql.Date(d.getTime()).toLocalDate();
    }
}
