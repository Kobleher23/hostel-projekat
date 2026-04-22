package com.example.demo.service;

import com.example.demo.dto.AdminDashboardDTO;
import com.example.demo.repository.RezervacijaRepository;
import com.example.demo.repository.SobaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
public class AdminDashboardService {

    private final RezervacijaRepository rezervacijaRepository;
    private final SobaRepository sobaRepository;
    private final AdminRezervacijaService adminRezervacijaService;
    private final AdminPorukaService adminPorukaService;

    public AdminDashboardService(RezervacijaRepository rezervacijaRepository,
                                 SobaRepository sobaRepository,
                                 AdminRezervacijaService adminRezervacijaService,
                                 AdminPorukaService adminPorukaService) {
        this.rezervacijaRepository = rezervacijaRepository;
        this.sobaRepository = sobaRepository;
        this.adminRezervacijaService = adminRezervacijaService;
        this.adminPorukaService = adminPorukaService;
    }

    @Transactional(readOnly = true)
    public AdminDashboardDTO getDashboardData() {
        long pendingCount   = rezervacijaRepository.countByStatus("PENDING");
        long confirmedCount = rezervacijaRepository.countByStatus("CONFIRMED");
        long slobodneSobe   = sobaRepository.countByStatus("AVAILABLE");
        BigDecimal prihod   = rezervacijaRepository.sumPrihodaTekucegMeseca();

        return new AdminDashboardDTO(
                pendingCount,
                confirmedCount,
                slobodneSobe,
                prihod != null ? prihod : BigDecimal.ZERO,
                adminRezervacijaService.getPending(),
                adminRezervacijaService.getNedavnih5(),
                adminPorukaService.getNedavnih5()
        );
    }
}
