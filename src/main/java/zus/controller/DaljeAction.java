package zus.controller;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import zus.model.PlanetaMisija;
import zus.model.PlanetaSatelit;
import zus.model.base.Server;
import zus.model.utility.JDBCUtils;

public class DaljeAction implements EventHandler<ActionEvent> {
    private PlanetaMisija selectedItem;
    private PlanetaSatelit planeta_satelit;
    private javafx.scene.control.TableView<PlanetaMisija> pt;
    public DaljeAction(javafx.scene.control.TableView<PlanetaMisija> pt) {
        this.pt = pt;
    }

    @Override
    public void handle(ActionEvent actionEvent) {
        selectedItem = pt.getSelectionModel().getSelectedItem();
        planeta_satelit = new PlanetaSatelit(selectedItem.getPlaneta_satelit_id(),selectedItem.getIme(),
                selectedItem.getTip(),selectedItem.getUdaljenost_od_zvezde(),selectedItem.getNajvisa_temp(),
                selectedItem.getNajniza_temp(), selectedItem.getProcenat_kiseonika(), selectedItem.getDrugi_gas(),
                selectedItem.getUk_procenat(),selectedItem.getVisina_g_polja(),selectedItem.getBrzina_orbitiranja(),
                selectedItem.getBroj_umrlih());

        Server.SERVER.setStambeniObjekti(JDBCUtils.prikazStambeniObjekat(planeta_satelit.getPlaneta_satelit_id()));
        Server.SERVER.setPrevozi(JDBCUtils.prikazPrevoza(planeta_satelit.getPlaneta_satelit_id()));
    }
}
