package zus.model;

import javax.swing.*;
import java.time.LocalDate;
import java.time.LocalTime;
public class PlanetaObjekatPutovanje {
    private String planeta_naziv;
    private String objekat_naziv;
    private  String prevozno_sredstvo;
    private String datum;
    private String vreme;

    public PlanetaObjekatPutovanje(String planeta_naziv, String objekat_naziv, String prevozno_sredstvo,
                                   LocalDate datum, LocalTime vreme) {
        this.planeta_naziv = planeta_naziv;
        this.objekat_naziv = objekat_naziv;
        this.prevozno_sredstvo = prevozno_sredstvo;
        this.datum = datum.toString();
        this.vreme = vreme.toString();
    }

    public String getPlaneta_naziv() {
        return planeta_naziv;
    }

    public void setPlaneta_naziv(String planeta_naziv) {
        this.planeta_naziv = planeta_naziv;
    }

    public String getObjekat_naziv() {
        return objekat_naziv;
    }

    public void setObjekat_naziv(String objekat_naziv) {
        this.objekat_naziv = objekat_naziv;
    }

    public String getPrevozno_sredstvo() {
        return prevozno_sredstvo;
    }

    public void setPrevozno_sredstvo(String prevozno_sredstvo) {
        this.prevozno_sredstvo = prevozno_sredstvo;
    }

    public String getDatum() {
        return datum;
    }

    public void setDatum(String datum) {
        this.datum = datum;
    }

    public String getVreme() {
        return vreme;
    }

    public void setVreme(String vreme) {
        this.vreme = vreme;
    }
}
