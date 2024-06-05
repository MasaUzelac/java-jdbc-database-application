package zus.model;

public class PlanetaMisija {
    private final int planeta_satelit_id;
    private String ime;
    private String tip;
    private int udaljenost_od_zvezde;
    private int najvisa_temp;
    private int najniza_temp;
    private int procenat_kiseonika;
    private String drugi_gas;
    private int uk_procenat;
    private int visina_g_polja;
    private int brzina_orbitiranja;
    private int broj_umrlih;
    private String nazivMisije;

    public PlanetaMisija(int planeta_satelit_id, String ime, String tip, int udaljenost_od_zvezde, int najvisa_temp,
                           int najniza_temp, int procenat_kiseonika, String drugi_gas, int uk_procenat, int visina_g_polja,
                           int brzina_orbitiranja, int broj_umrlih, String nazivMisije) {
        this.planeta_satelit_id = planeta_satelit_id;
        this.ime = ime;
        this.tip = tip;
        this.udaljenost_od_zvezde = udaljenost_od_zvezde;
        this.najvisa_temp = najvisa_temp;
        this.najniza_temp = najniza_temp;
        this.procenat_kiseonika = procenat_kiseonika;
        this.drugi_gas = drugi_gas;
        this.uk_procenat = uk_procenat;
        this.visina_g_polja = visina_g_polja;
        this.brzina_orbitiranja = brzina_orbitiranja;
        this.broj_umrlih = broj_umrlih;
        this.nazivMisije = nazivMisije;
    }

    public int getPlaneta_satelit_id() {
        return planeta_satelit_id;
    }

    public String getIme() {
        return ime;
    }

    public void setIme(String ime) {
        this.ime = ime;
    }

    public String getTip() {
        return tip;
    }

    public void setTip(String tip) {
        this.tip = tip;
    }

    public int getUdaljenost_od_zvezde() {
        return udaljenost_od_zvezde;
    }

    public void setUdaljenost_od_zvezde(int udaljenost_od_zvezde) {
        this.udaljenost_od_zvezde = udaljenost_od_zvezde;
    }

    public int getNajvisa_temp() {
        return najvisa_temp;
    }

    public void setNajvisa_temp(int najvisa_temp) {
        this.najvisa_temp = najvisa_temp;
    }

    public int getNajniza_temp() {
        return najniza_temp;
    }

    public void setNajniza_temp(int najniza_temp) {
        this.najniza_temp = najniza_temp;
    }

    public int getProcenat_kiseonika() {
        return procenat_kiseonika;
    }

    public void setProcenat_kiseonika(int procenat_kiseonika) {
        this.procenat_kiseonika = procenat_kiseonika;
    }

    public String getDrugi_gas() {
        return drugi_gas;
    }

    public void setDrugi_gas(String drugi_gas) {
        this.drugi_gas = drugi_gas;
    }

    public int getUk_procenat() {
        return uk_procenat;
    }

    public void setUk_procenat(int uk_procenat) {
        this.uk_procenat = uk_procenat;
    }

    public int getVisina_g_polja() {
        return visina_g_polja;
    }

    public void setVisina_g_polja(int visina_g_polja) {
        this.visina_g_polja = visina_g_polja;
    }

    public int getBrzina_orbitiranja() {
        return brzina_orbitiranja;
    }

    public void setBrzina_orbitiranja(int brzina_orbitiranja) {
        this.brzina_orbitiranja = brzina_orbitiranja;
    }

    public int getBroj_umrlih() {
        return broj_umrlih;
    }

    public void setBroj_umrlih(int broj_umrlih) {
        this.broj_umrlih = broj_umrlih;
    }

    public String getNazivMisije() {
        return nazivMisije;
    }

    public void setNazivMisije(String nazivMisije) {
        this.nazivMisije = nazivMisije;
    }
}
