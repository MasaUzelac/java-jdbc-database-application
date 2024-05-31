package zus.model;

import java.time.LocalDate;

public class Misija {

    private final int misija_id;
    //kom
    private int istrazivanje_id;

    private String naziv;

    private LocalDate datum_pocetka;

    private LocalDate datum_zavrsetka;

    public Misija(int misija_id, int istrazivanje_id, String naziv, LocalDate datum_pocetka, LocalDate datum_zavrsetka) {
        this.misija_id = misija_id;
        this.istrazivanje_id = istrazivanje_id;
        this.naziv = naziv;
        this.datum_pocetka = datum_pocetka;
        this.datum_zavrsetka = datum_zavrsetka;
    }

    public int getMisija_id() {
        return misija_id;
    }

    public int getIstrazivanje_id() {
        return istrazivanje_id;
    }

    public void setIstrazivanje_id(int istrazivanje_id) {
        this.istrazivanje_id = istrazivanje_id;
    }

    public String getNaziv() {
        return naziv;
    }

    public void setNaziv(String naziv) {
        this.naziv = naziv;
    }

    public LocalDate getDatum_pocetka() {
        return datum_pocetka;
    }

    public void setDatum_pocetka(LocalDate datum_pocetka) {
        this.datum_pocetka = datum_pocetka;
    }

    public LocalDate getDatum_zavrsetka() {
        return datum_zavrsetka;
    }

    public void setDatum_zavrsetka(LocalDate datum_zavrsetka) {
        this.datum_zavrsetka = datum_zavrsetka;
    }
}
