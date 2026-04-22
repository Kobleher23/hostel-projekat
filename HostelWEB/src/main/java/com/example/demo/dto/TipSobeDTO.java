package com.example.demo.dto;

public class TipSobeDTO {

    private int id;
    private String naziv;

    public TipSobeDTO(int id, String naziv) {
        this.id = id;
        this.naziv = naziv;
    }

    public int getId() {
        return id;
    }

    public String getNaziv() {
        return naziv;
    }
}
