package com.example.demo.dto;

import java.util.List;

public class MesecKalendara {

    private String naziv;
    private List<List<DanKalendara>> nedeljni;

    public MesecKalendara(String naziv, List<List<DanKalendara>> nedeljni) {
        this.naziv = naziv;
        this.nedeljni = nedeljni;
    }

    public String getNaziv() {
        return naziv;
    }

    public List<List<DanKalendara>> getNedeljni() {
        return nedeljni;
    }
}
