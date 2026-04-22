package com.example.demo.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public class AdminRezervacijaDTO {

    private int id;
    private String korisnikIme;
    private String korisnikPrezime;
    private String korisnikEmail;
    private int sobaId;
    private String sobaBrojSobe;
    private LocalDate datumOd;
    private LocalDate datumDo;
    private BigDecimal ukupnaCena;
    private String status;

    public AdminRezervacijaDTO(int id, String korisnikIme, String korisnikPrezime, String korisnikEmail,
                               int sobaId, String sobaBrojSobe, LocalDate datumOd, LocalDate datumDo,
                               BigDecimal ukupnaCena, String status) {
        this.id = id;
        this.korisnikIme = korisnikIme;
        this.korisnikPrezime = korisnikPrezime;
        this.korisnikEmail = korisnikEmail;
        this.sobaId = sobaId;
        this.sobaBrojSobe = sobaBrojSobe;
        this.datumOd = datumOd;
        this.datumDo = datumDo;
        this.ukupnaCena = ukupnaCena;
        this.status = status;
    }

    public int getId() {
        return id;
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

    public int getSobaId() {
        return sobaId;
    }

    public String getSobaBrojSobe() {
        return sobaBrojSobe;
    }

    public LocalDate getDatumOd() {
        return datumOd;
    }

    public LocalDate getDatumDo() {
        return datumDo;
    }

    public BigDecimal getUkupnaCena() {
        return ukupnaCena;
    }

    public String getStatus() {
        return status;
    }
}
