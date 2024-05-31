package zus.controller;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import zus.model.Korisnik;
import zus.model.Planeta_satelit;
import zus.model.base.Server;
import zus.model.utility.JDBCUtils;
import zus.view.MainView;

import java.util.List;

public class PasswordAction implements EventHandler<ActionEvent> {
    private Korisnik korisnik;

    private TextField email;

    private TextField lozinka;

    public PasswordAction(TextField email, TextField lozinka) {
        this.email = email;
        this.lozinka = lozinka;
    }

    public Korisnik getKorisnik() {
        return korisnik;
    }

    @Override
    public void handle(ActionEvent actionEvent) {
        korisnik = JDBCUtils.proveriKorisnika(email.getText(), lozinka.getText());
        if(korisnik != null){
            Stage stage = new MainView();
            List<Planeta_satelit> planete = JDBCUtils.proveriPlanetu();
            Server.SERVER.setPlanete(planete);
           // System.out.println(planete);
            stage.show();
        }
    }
}
