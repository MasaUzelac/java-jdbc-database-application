package zus.model;

import java.time.LocalDate;


public class Korisnik {

    private final int korisnik_id;

    private String ime;

    private String prezime;

    private LocalDate datum_rodjenja;

    private String email;

    private String adresa;

    private String lozinka;

    public Korisnik(int korisnik_id, String ime, String prezime, LocalDate datum_rodjenja, String email, String adresa, String lozinka) {
        this.korisnik_id = korisnik_id;
        this.ime = ime;
        this.prezime = prezime;
        this.datum_rodjenja = datum_rodjenja;
        this.email = email;
        this.adresa = adresa;
        this.lozinka = lozinka;
    }

    public int getKorisnik_id() {
        return korisnik_id;
    }

    public String getIme() {
        return ime;
    }

    public void setIme(String ime) {
        this.ime = ime;
    }

    public String getPrezime() {
        return prezime;
    }

    public void setPrezime(String prezime) {
        this.prezime = prezime;
    }

    public LocalDate getDatum_rodjenja() {
        return datum_rodjenja;
    }

    public void setDatum_rodjenja(LocalDate datum_rodjenja) {
        this.datum_rodjenja = datum_rodjenja;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getAdresa() {
        return adresa;
    }

    public void setAdresa(String adresa) {
        this.adresa = adresa;
    }

    public String getLozinka() {
        return lozinka;
    }

    public void setLozinka(String lozinka) {
        this.lozinka = lozinka;
    }
}
