package zus.model.base;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.TableView;
import zus.model.*;
import zus.model.utility.JDBCUtils;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class Server {
    private int korisnik_id;
    public static final Server SERVER = new Server();
    private List<Korisnik> korisnici = new ArrayList<>();
    private List<Osoba> osobe = new ArrayList<>();
    private List<PlanetaSatelit> planete = new ArrayList<>();
    private List<PlanetaMisija> planeteMisije = new ArrayList<>();
    private ObservableList<Stambeni_objekat> stambeniObjekti = FXCollections.observableArrayList();
    private ObservableList<Prevoz> prevozi = FXCollections.observableArrayList();
    private ObservableList<Putovanje> putovanja= FXCollections.observableArrayList();
    private ObservableList<PlanetaObjekatPutovanje> planeteObjektiPutovanja = FXCollections.observableArrayList();
    private TableView<PlanetaObjekatPutovanje> tvFinal;
    private Server() {
        this.setKorisnici(JDBCUtils.selectAllFromKorisnici());
        this.setPlaneteMisije(JDBCUtils.proveriPlanetu());
    }

    public List<Korisnik> getKorisnici() {
        return korisnici;
    }

    public void setKorisnici(Collection<Korisnik> korisnici) {
        this.korisnici.clear();
        this.korisnici.addAll(korisnici);
    }

    public List<PlanetaSatelit> getPlanete() {
        return planete;
    }

    public void setPlanete(List<PlanetaSatelit> planete) {
        this.planete.clear();
        this.planete.addAll(planete);
    }

    public void setKorisnici(List<Korisnik> korisnici) {
        this.korisnici = korisnici;
    }

    public List<PlanetaMisija> getPlaneteMisije() {
        return planeteMisije;
    }

    public void setPlaneteMisije(List<PlanetaMisija> planeteMisije) {
        this.planeteMisije.clear();
        this.planeteMisije.addAll(planeteMisije);
    }

    public ObservableList<Stambeni_objekat> getStambeniObjekti() {
        return stambeniObjekti;
    }
    public void setStambeniObjekti(ObservableList<Stambeni_objekat> stambeniObjekti) {
        this.stambeniObjekti.clear();
        this.stambeniObjekti.addAll(stambeniObjekti);
    }
    public ObservableList<Prevoz> getPrevozi() {
        return prevozi;
    }
    public void setPrevozi(ObservableList<Prevoz> prevozi) {
        this.prevozi.clear();
        this.prevozi.addAll(prevozi);
    }

    public ObservableList<Putovanje> getPutovanja() {
        return putovanja;
    }

    public void setPutovanja(ObservableList<Putovanje> putovanja) {
        this.putovanja.clear();
        this.putovanja.addAll(putovanja);
    }

    public int getKorisnik_id() {
        return korisnik_id;
    }

    public void setKorisnik_id(int korisnik_id) {
        this.korisnik_id = korisnik_id;
    }

    public List<Osoba> getOsobe() {
        return osobe;
    }

    public void setOsobe(List<Osoba> osobe) {
        this.osobe.clear();
        this.osobe.addAll(osobe);
    }

    public ObservableList<PlanetaObjekatPutovanje> getPlaneteObjektiPutovanja() {
        return planeteObjektiPutovanja;
    }

    public void setPlaneteObjektiPutovanja(ObservableList<PlanetaObjekatPutovanje> planeteObjektiPutovanja) {
        this.planeteObjektiPutovanja.clear();
        this.planeteObjektiPutovanja.addAll(planeteObjektiPutovanja);
    }

    public TableView<PlanetaObjekatPutovanje> getTvFinal() {
        return tvFinal;
    }

    public void setTvFinal(TableView<PlanetaObjekatPutovanje> tvFinal) {
        this.tvFinal = tvFinal;
    }
}