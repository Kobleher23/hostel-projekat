package com.example.demo.dto;

public class DanKalendara {

    private String datum;
    private int dayNum;
    private boolean zauzet;
    private boolean prosao;
    private boolean pocetak;
    private boolean kraj;
    private boolean izabrano;

    public DanKalendara(String datum, int dayNum, boolean zauzet, boolean prosao, boolean pocetak,
                        boolean kraj, boolean izabrano) {
        this.datum = datum;
        this.dayNum = dayNum;
        this.zauzet = zauzet;
        this.prosao = prosao;
        this.pocetak = pocetak;
        this.kraj = kraj;
        this.izabrano = izabrano;
    }

    public String getDatum() {
        return datum;
    }

    public int getDayNum() {
        return dayNum;
    }

    public boolean isZauzet() {
        return zauzet;
    }

    public boolean isProsao() {
        return prosao;
    }

    public boolean isPocetak() {
        return pocetak;
    }

    public boolean isKraj() {
        return kraj;
    }

    public boolean isIzabrano() {
        return izabrano;
    }
}
