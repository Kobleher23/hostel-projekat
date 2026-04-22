package com.example.demo.dto;

import java.sql.Timestamp;

public class PorukaDTO {

    private int id;
    private String tekst;
    private Timestamp vreme;
    private String posiljalacTip;
    private String korisnikIme;
    private String korisnikPrezime;
    private String korisnikEmail;

    public PorukaDTO(int id, String tekst, Timestamp vreme, String posiljalacTip, String korisnikIme,
                     String korisnikPrezime, String korisnikEmail) {
        this.id = id;
        this.tekst = tekst;
        this.vreme = vreme;
        this.posiljalacTip = posiljalacTip;
        this.korisnikIme = korisnikIme;
        this.korisnikPrezime = korisnikPrezime;
        this.korisnikEmail = korisnikEmail;
    }

    public int getId() {
        return id;
    }

    public String getTekst() {
        return tekst;
    }

    public Timestamp getVreme() {
        return vreme;
    }

    public String getPosiljalacTip() {
        return posiljalacTip;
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
