package zus.model;

import java.time.LocalDate;
import java.time.LocalTime;

public class Prevoz {
    private int prevoz_id;
    private int planeta_id;
    private String prevozno_sredstvo;
    private LocalDate datum;
    private LocalTime vreme;

    public Prevoz(int prevoz_id, int planeta_id, String prevozno_sredstvo, LocalDate datum, LocalTime vreme) {
        this.prevoz_id = prevoz_id;
        this.planeta_id = planeta_id;
        this.prevozno_sredstvo = prevozno_sredstvo;
        this.datum = datum;
        this.vreme = vreme;
    }

    public int getPrevoz_id() {
        return prevoz_id;
    }

    public void setPrevoz_id(int prevoz_id) {
        this.prevoz_id = prevoz_id;
    }

    public int getPlaneta_id() {
        return planeta_id;
    }

    public void setPlaneta_id(int planeta_id) {
        this.planeta_id = planeta_id;
    }

    public String getPrevozno_sredstvo() {
        return prevozno_sredstvo;
    }

    public void setPrevozno_sredstvo(String prevozno_sredstvo) {
        this.prevozno_sredstvo = prevozno_sredstvo;
    }

    public LocalDate getDatum() {
        return datum;
    }

    public void setDatum(LocalDate datum) {
        this.datum = datum;
    }

    public LocalTime getVreme() {
        return vreme;
    }

    public void setVreme(LocalTime vreme) {
        this.vreme = vreme;
    }

    @Override
    public String toString() {
        return prevozno_sredstvo + " " + datum + " " + vreme;
    }
}
