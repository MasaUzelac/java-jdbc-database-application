package zus.model;

import java.time.LocalDate;

public class Kupovina {

    private final int kupovina_id;
    //
    private int korisnik_id;
    //
    private int objekat_id;

    private LocalDate datum;

    public Kupovina(int kupovina_id, int korisnik_id, int objekat_id, LocalDate datum) {
        this.kupovina_id = kupovina_id;
        this.korisnik_id = korisnik_id;
        this.objekat_id = objekat_id;
        this.datum = datum;
    }

    public int getKupovina_id() {
        return kupovina_id;
    }

    public int getKorisnik_id() {
        return korisnik_id;
    }

    public void setKorisnik_id(int korisnik_id) {
        this.korisnik_id = korisnik_id;
    }

    public int getObjekat_id() {
        return objekat_id;
    }

    public void setObjekat_id(int objekat_id) {
        this.objekat_id = objekat_id;
    }

    public LocalDate getDatum() {
        return datum;
    }

    public void setDatum(LocalDate datum) {
        this.datum = datum;
    }
}
