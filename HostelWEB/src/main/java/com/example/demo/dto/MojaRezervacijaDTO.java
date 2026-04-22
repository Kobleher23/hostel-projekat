package com.example.demo.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public class MojaRezervacijaDTO {

    private int id;
    private LocalDate datumOd;
    private LocalDate datumDo;
    private BigDecimal ukupnaCena;
    private String status;
    private int sobaId;
    private String sobaBrojSobe;
    private boolean imaRecenziju;

    public MojaRezervacijaDTO(int id, LocalDate datumOd, LocalDate datumDo,
                               BigDecimal ukupnaCena, String status,
                               int sobaId, String sobaBrojSobe, boolean imaRecenziju) {
        this.id = id;
        this.datumOd = datumOd;
        this.datumDo = datumDo;
        this.ukupnaCena = ukupnaCena;
        this.status = status;
        this.sobaId = sobaId;
        this.sobaBrojSobe = sobaBrojSobe;
        this.imaRecenziju = imaRecenziju;
    }

    public int getId() { return id; }
    public LocalDate getDatumOd() { return datumOd; }
    public LocalDate getDatumDo() { return datumDo; }
    public BigDecimal getUkupnaCena() { return ukupnaCena; }
    public String getStatus() { return status; }
    public int getSobaId() { return sobaId; }
    public String getSobaBrojSobe() { return sobaBrojSobe; }
    public boolean isImaRecenziju() { return imaRecenziju; }
}
