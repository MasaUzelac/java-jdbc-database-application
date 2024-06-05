package zus.model;

public class Kupovina {
    private final int kupovina_id;
    private int korisnik_id;
    private int objekat_id;
    private int putovanje_id;

    public Kupovina(int kupovina_id, int korisnik_id, int objekat_id, int putovanje_id) {
        this.kupovina_id = kupovina_id;
        this.korisnik_id = korisnik_id;
        this.objekat_id = objekat_id;
        this.putovanje_id = putovanje_id;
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

    public int getPutovanje_iidd() {
        return putovanje_id;
    }

    public void setPutovanje_iidd(int putovanje_id) {
        this.putovanje_id = putovanje_id;
    }
}
