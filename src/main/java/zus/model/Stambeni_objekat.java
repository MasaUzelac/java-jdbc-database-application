package zus.model;

public class Stambeni_objekat {
    private final int objekat_id;
    private int planeta_satelit_idd;
    private String naziv;
    private int kapacitet;

    public Stambeni_objekat(int objekat_id, int planeta_satelit_idd, String naziv, int kapacitet) {
        this.objekat_id = objekat_id;
        this.planeta_satelit_idd = planeta_satelit_idd;
        this.naziv = naziv;
        this.kapacitet = kapacitet;
    }

    public int getObjekat_id() {
        return objekat_id;
    }

    public int getPlaneta_satelit_idd() {
        return planeta_satelit_idd;
    }

    public void setPlaneta_satelit_idd(int planeta_satelit_idd) {
        this.planeta_satelit_idd = planeta_satelit_idd;
    }

    public String getNaziv() {
        return naziv;
    }

    public void setNaziv(String naziv) {
        this.naziv = naziv;
    }

    public int getKapacitet() {
        return kapacitet;
    }

    public void setKapacitet(int kapacitet) {
        this.kapacitet = kapacitet;
    }

    @Override
    public String toString() {
        return naziv + " kapacitet " + kapacitet;
    }
}
