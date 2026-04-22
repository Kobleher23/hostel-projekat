package com.example.demo.dto;

import java.time.LocalDate;

public class RezervacijaFormDTO {

    private int sobaId;
    private LocalDate datumOd;
    private LocalDate datumDo;

    public RezervacijaFormDTO() {
    }

    public int getSobaId() {
        return sobaId;
    }

    public void setSobaId(int sobaId) {
        this.sobaId = sobaId;
    }

    public LocalDate getDatumOd() {
        return datumOd;
    }

    public void setDatumOd(LocalDate datumOd) {
        this.datumOd = datumOd;
    }

    public LocalDate getDatumDo() {
        return datumDo;
    }

    public void setDatumDo(LocalDate datumDo) {
        this.datumDo = datumDo;
    }
}
