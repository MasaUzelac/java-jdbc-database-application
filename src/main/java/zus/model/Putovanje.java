package zus.model;

import java.time.LocalDate;
import java.time.LocalTime;

public class Putovanje {
    private final int putovanje_id;
    private int korisnik_idd;
    private int destinacija; //id planete
    private int stambeni_objekat_idd;
    private String prevozno_sredstvo;
    private LocalDate datum_polaska;
    private LocalTime vreme;

    public Putovanje(int putovanje_id, int korisnik_idd, int destinacija, int stambeni_objekat_idd,
                     String prevozno_sredstvo, LocalDate datum_polaska, LocalTime vreme) {
        this.putovanje_id = putovanje_id;
        this.korisnik_idd = korisnik_idd;
        this.stambeni_objekat_idd = stambeni_objekat_idd;
        this.destinacija = destinacija;
        this.prevozno_sredstvo = prevozno_sredstvo;
        this.datum_polaska = datum_polaska;
        this.vreme = vreme;
    }

    public int getPutovanje_id() {
        return putovanje_id;
    }

    public int getKorisnik_idd() {
        return korisnik_idd;
    }

    public void setKorisnik_idd(int korisnik_idd) {
        this.korisnik_idd = korisnik_idd;
    }

    public int getDestinacija() {
        return destinacija;
    }

    public void setDestinacija(int destinacija) {
        this.destinacija = destinacija;
    }

    public int getStambeni_objekat_idd() {
        return stambeni_objekat_idd;
    }

    public void setStambeni_objekat_idd(int stambeni_objekat_idd) {
        this.stambeni_objekat_idd = stambeni_objekat_idd;
    }

    public String getPrevozno_sredstvo() {
        return prevozno_sredstvo;
    }

    public void setPrevozno_sredstvo(String prevozno_sredstvo) {
        this.prevozno_sredstvo = prevozno_sredstvo;
    }

    public LocalDate getDatum_polaska() {
        return datum_polaska;
    }

    public void setDatum_polaska(LocalDate datum_polaska) {
        this.datum_polaska = datum_polaska;
    }

    public LocalTime getVreme() {
        return vreme;
    }

    public void setVreme(LocalTime vreme) {
        this.vreme = vreme;
    }
}
