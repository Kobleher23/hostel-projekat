package com.example.demo.dto;

import java.sql.Timestamp;

public class RecenzijaDTO {

    private int id;
    private String komentar;
    private int ocena;
    private Timestamp vreme;
    private String korisnikIme;
    private String korisnikPrezime;
    private String sobaBrojSobe;

    public RecenzijaDTO(int id, String komentar, int ocena, Timestamp vreme,
                        String korisnikIme, String korisnikPrezime, String sobaBrojSobe) {
        this.id = id;
        this.komentar = komentar;
        this.ocena = ocena;
        this.vreme = vreme;
        this.korisnikIme = korisnikIme;
        this.korisnikPrezime = korisnikPrezime;
        this.sobaBrojSobe = sobaBrojSobe;
    }

    public int getId() { return id; }
    public String getKomentar() { return komentar; }
    public int getOcena() { return ocena; }
    public Timestamp getVreme() { return vreme; }
    public String getKorisnikIme() { return korisnikIme; }
    public String getKorisnikPrezime() { return korisnikPrezime; }
    public String getSobaBrojSobe() { return sobaBrojSobe; }
}
