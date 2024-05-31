package zus.controller;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import zus.model.Korisnik;
import zus.model.utility.JDBCUtils;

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
            Stage stage = new Stage();
            stage.show();
        }
    }
}
