package com.example.demo.dto;

import java.math.BigDecimal;
import java.util.List;

public class AdminDashboardDTO {

    private long pendingCount;
    private long confirmedCount;
    private long slobodneSobe;
    private BigDecimal prihodMeseca;
    private List<AdminRezervacijaDTO> pendingRezervacije;
    private List<AdminRezervacijaDTO> nedavneRezervacije;
    private List<PorukaDTO> nedavnePoruke;

    public AdminDashboardDTO(long pendingCount, long confirmedCount, long slobodneSobe, BigDecimal prihodMeseca,
                             List<AdminRezervacijaDTO> pendingRezervacije,
                             List<AdminRezervacijaDTO> nedavneRezervacije,
                             List<PorukaDTO> nedavnePoruke) {
        this.pendingCount = pendingCount;
        this.confirmedCount = confirmedCount;
        this.slobodneSobe = slobodneSobe;
        this.prihodMeseca = prihodMeseca;
        this.pendingRezervacije = pendingRezervacije;
        this.nedavneRezervacije = nedavneRezervacije;
        this.nedavnePoruke = nedavnePoruke;
    }

    public long getPendingCount() {
        return pendingCount;
    }

    public long getConfirmedCount() {
        return confirmedCount;
    }

    public long getSlobodneSobe() {
        return slobodneSobe;
    }

    public BigDecimal getPrihodMeseca() {
        return prihodMeseca;
    }

    public List<AdminRezervacijaDTO> getPendingRezervacije() {
        return pendingRezervacije;
    }

    public List<AdminRezervacijaDTO> getNedavneRezervacije() {
        return nedavneRezervacije;
    }

    public List<PorukaDTO> getNedavnePoruke() {
        return nedavnePoruke;
    }
}
