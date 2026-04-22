package com.example.demo.dto;

public class AmenityDTO {

    private int id;
    private String naziv;

    public AmenityDTO(int id, String naziv) {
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
