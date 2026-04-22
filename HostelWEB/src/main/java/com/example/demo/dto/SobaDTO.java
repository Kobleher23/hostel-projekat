package com.example.demo.dto;

import java.math.BigDecimal;
import java.util.List;

public class SobaDTO {

    private int id;
    private String brojSobe;
    private int kapacitet;
    private BigDecimal cenaPoNoci;
    private String opis;
    private String status;
    private String tipSobeNaziv;
    private List<String> amenityNazivi;
    private List<String> slikeUrls;
    private Double prosecnaOcena;

    public SobaDTO(int id, String brojSobe, int kapacitet, BigDecimal cenaPoNoci, String opis,
                   String status, String tipSobeNaziv, List<String> amenityNazivi,
                   List<String> slikeUrls, Double prosecnaOcena) {
        this.id = id;
        this.brojSobe = brojSobe;
        this.kapacitet = kapacitet;
        this.cenaPoNoci = cenaPoNoci;
        this.opis = opis;
        this.status = status;
        this.tipSobeNaziv = tipSobeNaziv;
        this.amenityNazivi = amenityNazivi;
        this.slikeUrls = slikeUrls;
        this.prosecnaOcena = prosecnaOcena;
    }

    public int getId() { return id; }
    public String getBrojSobe() { return brojSobe; }
    public int getKapacitet() { return kapacitet; }
    public BigDecimal getCenaPoNoci() { return cenaPoNoci; }
    public String getOpis() { return opis; }
    public String getStatus() { return status; }
    public String getTipSobeNaziv() { return tipSobeNaziv; }
    public List<String> getAmenityNazivi() { return amenityNazivi; }
    public List<String> getSlikeUrls() { return slikeUrls; }
    public Double getProsecnaOcena() { return prosecnaOcena; }
}
