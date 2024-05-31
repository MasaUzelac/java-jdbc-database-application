package zus.model.base;

import zus.model.Korisnik;
import zus.model.Planeta_satelit;
import zus.model.utility.JDBCUtils;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class Server {

    public static final Server SERVER = new Server();

    private List<Korisnik> korisnici = new ArrayList<>();

    private List<Planeta_satelit> planete = new ArrayList<>();

    private Server() {
        this.setKorisnici(JDBCUtils.selectAllFromKorisnici());
        this.setPlanete(JDBCUtils.proveriPlanetu());
    }

    public List<Korisnik> getKorisnici() {
        return korisnici;
    }

    public void setKorisnici(Collection<Korisnik> korisnici) {
        this.korisnici.clear();
        this.korisnici.addAll(korisnici);
    }

    public List<Planeta_satelit> getPlanete() {
        return planete;
    }

    public void setPlanete(List<Planeta_satelit> planete) {
        this.planete.clear();
        this.planete.addAll(planete);
    }
}
