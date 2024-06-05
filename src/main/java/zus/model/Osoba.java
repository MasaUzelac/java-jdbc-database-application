package zus.model;

public class Osoba {
    private int korisnik_id;
    private String ime_osobe;
    private String prezime_osobe;
    private int godine;

    public Osoba(int korisnik_id, String ime_osobe, String prezime_osobe, int godine) {
        this.korisnik_id = korisnik_id;
        this.ime_osobe = ime_osobe;
        this.prezime_osobe = prezime_osobe;
        this.godine = godine;
    }

    public int getKorisnik_id() {
        return korisnik_id;
    }

    public void setKorisnik_id(int korisnik_id) {
        this.korisnik_id = korisnik_id;
    }

    public String getIme_osobe() {
        return ime_osobe;
    }

    public void setIme_osobe(String ime_osobe) {
        this.ime_osobe = ime_osobe;
    }

    public String getPrezime_osobe() {
        return prezime_osobe;
    }

    public void setPrezime_osobe(String prezime_osobe) {
        this.prezime_osobe = prezime_osobe;
    }

    public int getGodine() {
        return godine;
    }

    public void setGodine(int godine) {
        this.godine = godine;
    }
}
