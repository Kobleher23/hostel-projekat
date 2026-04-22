package com.example.demo.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public class RezervacijaDTO {

    private int id;
    private LocalDate datumOd;
    private LocalDate datumDo;
    private String status;
    private BigDecimal ukupnaCena;
    private int sobaId;
    private String sobaBrojSobe;
    private String korisnikIme;
    private String korisnikPrezime;
    private String korisnikEmail;

    public RezervacijaDTO(int id, LocalDate datumOd, LocalDate datumDo, String status, BigDecimal ukupnaCena,
                          int sobaId, String sobaBrojSobe, String korisnikIme, String korisnikPrezime,
                          String korisnikEmail) {
        this.id = id;
        this.datumOd = datumOd;
        this.datumDo = datumDo;
        this.status = status;
        this.ukupnaCena = ukupnaCena;
        this.sobaId = sobaId;
        this.sobaBrojSobe = sobaBrojSobe;
        this.korisnikIme = korisnikIme;
        this.korisnikPrezime = korisnikPrezime;
        this.korisnikEmail = korisnikEmail;
    }

    public int getId() {
        return id;
    }

    public LocalDate getDatumOd() {
        return datumOd;
    }

    public LocalDate getDatumDo() {
        return datumDo;
    }

    public String getStatus() {
        return status;
    }

    public BigDecimal getUkupnaCena() {
        return ukupnaCena;
    }

    public int getSobaId() {
        return sobaId;
    }

    public String getSobaBrojSobe() {
        return sobaBrojSobe;
    }

    public String getKorisnikIme() {
        return korisnikIme;
    }

    public String getKorisnikPrezime() {
        return korisnikPrezime;
    }

    public String getKorisnikEmail() {
        return korisnikEmail;
    }
}
