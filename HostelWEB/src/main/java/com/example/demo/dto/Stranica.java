package com.example.demo.dto;

import java.util.List;

public class Stranica<T> {

    private final List<T> stavke;
    private final int trenutnaStrana;
    private final int ukupnoStrana;
    private final int ukupnoStavki;

    public Stranica(List<T> sve, int strana, int velicina) {
        this.ukupnoStavki = sve.size();
        this.ukupnoStrana = ukupnoStavki == 0 ? 1 : (int) Math.ceil((double) ukupnoStavki / velicina);
        this.trenutnaStrana = Math.max(1, Math.min(strana, this.ukupnoStrana));

        int od  = (this.trenutnaStrana - 1) * velicina;
        int do_ = Math.min(od + velicina, ukupnoStavki);
        this.stavke = od < ukupnoStavki ? sve.subList(od, do_) : List.of();
    }

    public List<T> getStavke()        { return stavke; }
    public int getTrenutnaStrana()    { return trenutnaStrana; }
    public int getUkupnoStrana()      { return ukupnoStrana; }
    public int getUkupnoStavki()      { return ukupnoStavki; }
    public boolean isImaPrethodni()   { return trenutnaStrana > 1; }
    public boolean isImaSledeci()     { return trenutnaStrana < ukupnoStrana; }
    public int getPrethodnаStrana()   { return trenutnaStrana - 1; }
    public int getSledeciStrana()     { return trenutnaStrana + 1; }
}
