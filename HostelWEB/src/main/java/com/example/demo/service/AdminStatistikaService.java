package com.example.demo.service;

import com.example.demo.dto.StatistikaDTO;
import com.example.demo.repository.KorisnikRepository;
import com.example.demo.repository.RezervacijaRepository;
import com.example.demo.repository.SobaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
public class AdminStatistikaService {

    private final RezervacijaRepository rezervacijaRepository;
    private final SobaRepository sobaRepository;
    private final KorisnikRepository korisnikRepository;

    public AdminStatistikaService(RezervacijaRepository rezervacijaRepository,
                                  SobaRepository sobaRepository,
                                  KorisnikRepository korisnikRepository) {
        this.rezervacijaRepository = rezervacijaRepository;
        this.sobaRepository = sobaRepository;
        this.korisnikRepository = korisnikRepository;
    }

    @Transactional(readOnly = true)
    public StatistikaDTO getStatistika() {
        BigDecimal prihodMeseca = rezervacijaRepository.sumPrihodaTekucegMeseca();
        BigDecimal ukupanPrihod = rezervacijaRepository.sumUkupanPrihod();

        return new StatistikaDTO(
                rezervacijaRepository.count(),
                rezervacijaRepository.countByStatus("PENDING"),
                rezervacijaRepository.countByStatus("CONFIRMED"),
                rezervacijaRepository.countByStatus("OTKAZANA"),
                rezervacijaRepository.countByStatus("COMPLETED"),
                prihodMeseca != null ? prihodMeseca : BigDecimal.ZERO,
                ukupanPrihod != null ? ukupanPrihod : BigDecimal.ZERO,
                korisnikRepository.count(),
                sobaRepository.count(),
                sobaRepository.countByStatus("AVAILABLE")
        );
    }
}
