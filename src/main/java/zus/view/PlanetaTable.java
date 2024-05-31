package zus.view;

import javafx.collections.FXCollections;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import zus.model.Misija;
import zus.model.Planeta_satelit;

import java.util.List;

public class PlanetaTable extends TableView<Planeta_satelit> {
    public PlanetaTable(List<Planeta_satelit> values) {
        super(FXCollections.observableArrayList(values));

        TableColumn<Planeta_satelit, String> tcime = new TableColumn<>("Ime");
        TableColumn<Planeta_satelit, String> tctip = new TableColumn<>("Tip");
        TableColumn<Planeta_satelit, Integer> tcudaljenost = new TableColumn<>("Udaljenost od zvezde");
        TableColumn<Planeta_satelit, Integer> tcnajvisa_temp = new TableColumn<>("Najvisa temp");
        TableColumn<Planeta_satelit, Integer> tcnajniza_temp = new TableColumn<>("Najniza temp");
        TableColumn<Planeta_satelit, Integer> tcprocenat_kis = new TableColumn<>("Procenat kiseonika");
        TableColumn<Planeta_satelit, String> tcdrugi_gas = new TableColumn<>("Drugi gas");
        TableColumn<Planeta_satelit, Integer> tcuk = new TableColumn<>("Ukupno");
        TableColumn<Planeta_satelit, Integer> tcvisina = new TableColumn<>("Visina gravitacionog polja");
        TableColumn<Planeta_satelit, Integer> tcbrzina = new TableColumn<>("Brzina orbitiranja");
        TableColumn<Planeta_satelit, Integer> tcbr = new TableColumn<>("Broj umrlih");
        //TableColumn<Misija, String> tcnaziv = new TableColumn<>("Naziv misije");

        tcime.setCellValueFactory(new PropertyValueFactory<>("ime"));
        tctip.setCellValueFactory(new PropertyValueFactory<>("tip"));
        tcudaljenost.setCellValueFactory(new PropertyValueFactory<>("udaljenost_od_zvezde"));
        tcnajvisa_temp.setCellValueFactory(new PropertyValueFactory<>("najvisa_temp"));
        tcnajniza_temp.setCellValueFactory(new PropertyValueFactory<>("najniza_temp"));
        tcprocenat_kis.setCellValueFactory(new PropertyValueFactory<>("procenat_kiseonika"));
        tcdrugi_gas.setCellValueFactory(new PropertyValueFactory<>("drugi_gas"));
        tcuk.setCellValueFactory(new PropertyValueFactory<>("uk_procenat"));
        tcvisina.setCellValueFactory(new PropertyValueFactory<>("visina_g_polja"));
        tcbrzina.setCellValueFactory(new PropertyValueFactory<>("brzina_orbitiranja"));
        tcbr.setCellValueFactory(new PropertyValueFactory<>("broj_umrlih"));
        //tcnaziv.setCellValueFactory(new PropertyValueFactory<>("naziv"));


        super.getColumns().add(tcime);
        super.getColumns().add(tctip);
        super.getColumns().add(tcudaljenost);
        super.getColumns().add(tcnajvisa_temp);
        super.getColumns().add(tcnajniza_temp);
        super.getColumns().add(tcprocenat_kis);
        super.getColumns().add(tcdrugi_gas);
        super.getColumns().add(tcuk);
        super.getColumns().add(tcvisina);
        super.getColumns().add(tcbrzina);
        super.getColumns().add(tcbr);

        //super.getColumns().add(tcnaziv);
    }
}
