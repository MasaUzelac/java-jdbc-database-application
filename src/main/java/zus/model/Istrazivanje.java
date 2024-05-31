package zus.model;

import java.time.LocalDate;

public class Istrazivanje {

    private final int istrazivanje_id;

    private LocalDate datum;
    //komentar
    private int planeta_satelit_id;

    public Istrazivanje(int istrazivanje_id, LocalDate datum, int planeta_satelit_id) {
        this.istrazivanje_id = istrazivanje_id;
        this.datum = datum;
        this.planeta_satelit_id = planeta_satelit_id;
    }

    public int getIstrazivanje_id() {
        return istrazivanje_id;
    }

    public LocalDate getDatum() {
        return datum;
    }

    public void setDatum(LocalDate datum) {
        this.datum = datum;
    }

    public int getPlaneta_satelit_id() {
        return planeta_satelit_id;
    }

    public void setPlaneta_satelit_id(int planeta_satelit_id) {
        this.planeta_satelit_id = planeta_satelit_id;
    }
}
