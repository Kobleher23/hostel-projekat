package com.example.demo.dto;

import java.math.BigDecimal;

public class StatistikaDTO {

    private long ukupnoRezervacija;
    private long pendingCount;
    private long confirmedCount;
    private long cancelledCount;
    private long completedCount;
    private BigDecimal prihodMeseca;
    private BigDecimal ukupanPrihod;
    private long ukupnoKorisnika;
    private long ukupnoSoba;
    private long slobodneSobe;

    public StatistikaDTO(long ukupnoRezervacija, long pendingCount, long confirmedCount, long cancelledCount,
                         long completedCount, BigDecimal prihodMeseca, BigDecimal ukupanPrihod,
                         long ukupnoKorisnika, long ukupnoSoba, long slobodneSobe) {
        this.ukupnoRezervacija = ukupnoRezervacija;
        this.pendingCount = pendingCount;
        this.confirmedCount = confirmedCount;
        this.cancelledCount = cancelledCount;
        this.completedCount = completedCount;
        this.prihodMeseca = prihodMeseca;
        this.ukupanPrihod = ukupanPrihod;
        this.ukupnoKorisnika = ukupnoKorisnika;
        this.ukupnoSoba = ukupnoSoba;
        this.slobodneSobe = slobodneSobe;
    }

    public long getUkupnoRezervacija() {
        return ukupnoRezervacija;
    }

    public long getPendingCount() {
        return pendingCount;
    }

    public long getConfirmedCount() {
        return confirmedCount;
    }

    public long getCancelledCount() {
        return cancelledCount;
    }

    public long getCompletedCount() {
        return completedCount;
    }

    public BigDecimal getPrihodMeseca() {
        return prihodMeseca;
    }

    public BigDecimal getUkupanPrihod() {
        return ukupanPrihod;
    }

    public long getUkupnoKorisnika() {
        return ukupnoKorisnika;
    }

    public long getUkupnoSoba() {
        return ukupnoSoba;
    }

    public long getSlobodneSobe() {
        return slobodneSobe;
    }
}
