package com.example.demo.dto;

import java.math.BigDecimal;

public class IzvestajStavkaDTO {

    private String brojSobe;
    private String korisnikIme;
    private String korisnikPrezime;
    private String datumOdStr;
    private String datumDoStr;
    private Long brNoci;
    private BigDecimal ukupnaCena;

    public IzvestajStavkaDTO(String brojSobe, String korisnikIme, String korisnikPrezime,
                              String datumOdStr, String datumDoStr,
                              Long brNoci, BigDecimal ukupnaCena) {
        this.brojSobe = brojSobe;
        this.korisnikIme = korisnikIme;
        this.korisnikPrezime = korisnikPrezime;
        this.datumOdStr = datumOdStr;
        this.datumDoStr = datumDoStr;
        this.brNoci = brNoci;
        this.ukupnaCena = ukupnaCena;
    }

    public String getBrojSobe()      { return brojSobe; }
    public String getKorisnikIme()   { return korisnikIme; }
    public String getKorisnikPrezime() { return korisnikPrezime; }
    public String getDatumOdStr()    { return datumOdStr; }
    public String getDatumDoStr()    { return datumDoStr; }
    public Long getBrNoci()          { return brNoci; }
    public BigDecimal getUkupnaCena() { return ukupnaCena; }
}
