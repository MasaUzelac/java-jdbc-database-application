package zus.controller;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableView;
import zus.model.PlanetaObjekatPutovanje;
import zus.model.Prevoz;
import zus.model.Stambeni_objekat;
import zus.model.base.Server;
import zus.model.utility.JDBCUtils;

import java.time.LocalDate;
import java.time.LocalTime;

public class KupiAction implements EventHandler<ActionEvent> {
    private int korisnik_id;
    private int objekat_id;
    private int destinacija; //id planete
    private String prevozno_sredstvo;
    private LocalDate datum_polaska;
    private LocalTime vreme;
    private ComboBox<Stambeni_objekat> cbStObj;
    private ComboBox<Prevoz> cbPrevoz;
    private TableView<PlanetaObjekatPutovanje> tvFinal;

    public KupiAction(ComboBox<Stambeni_objekat> cbStObj, ComboBox<Prevoz> cbPrevoz, TableView<PlanetaObjekatPutovanje> tvFinal) {
        this.cbStObj = cbStObj;
        this.cbPrevoz = cbPrevoz;
        this.tvFinal = tvFinal;
    }

    @Override
    public void handle(ActionEvent actionEvent) {
        Stambeni_objekat s = cbStObj.getSelectionModel().getSelectedItem();
        Prevoz p = cbPrevoz.getSelectionModel().getSelectedItem();

        objekat_id = s.getObjekat_id();
        korisnik_id = Server.SERVER.getKorisnik_id();
        destinacija = s.getPlaneta_satelit_idd();
        prevozno_sredstvo = p.getPrevozno_sredstvo();
        datum_polaska = p.getDatum();
        vreme = p.getVreme();

        JDBCUtils.insertIntoPutovanje(korisnik_id,destinacija,objekat_id,prevozno_sredstvo,datum_polaska,vreme);
        JDBCUtils.insertIntoKupovina(korisnik_id,objekat_id,JDBCUtils.getPutovanjeId(korisnik_id,destinacija,objekat_id,prevozno_sredstvo,datum_polaska,vreme));
        Server.SERVER.setPlaneteObjektiPutovanja(JDBCUtils.prikazPlanetaObjekatPutovanje(korisnik_id));
        tvFinal.setItems(Server.SERVER.getPlaneteObjektiPutovanja());
    }
}
