package zus.controller;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;
import zus.model.Korisnik;
import zus.model.base.Server;
import zus.model.utility.JDBCUtils;

import java.time.LocalDate;
import java.util.List;

public class RegistracijaAction implements EventHandler<ActionEvent> {
    private final TextField imeTextField;
    private final TextField prezimeTextField;
    private final DatePicker dateOfBirthPicker;
    private final TextField emailTextField;
    private final TextField adresaTextField;
    private final TextField lozinkaTextField;

    public RegistracijaAction(TextField imeTextField, TextField prezimeTextField, DatePicker dateOfBirthPicker, TextField emailTextField, TextField adresaTextField, TextField lozinkaTextField) {
        this.imeTextField = imeTextField;
        this.prezimeTextField = prezimeTextField;
        this.dateOfBirthPicker = dateOfBirthPicker;
        this.emailTextField = emailTextField;
        this.adresaTextField = adresaTextField;
        this.lozinkaTextField = lozinkaTextField;
    }

    @Override
    public void handle(ActionEvent actionEvent) {
        String ime = this.imeTextField.getText().trim();
        String prezime = this.prezimeTextField.getText().trim();
        LocalDate datum_rodjenja = this.dateOfBirthPicker.getValue();
        String email = this.emailTextField.getText().trim();
        String adresa = this.adresaTextField.getText().trim();
        String lozinka = this.lozinkaTextField.getText().trim();
        JDBCUtils.insertIntoKorisnici(ime, prezime, datum_rodjenja, email, adresa, lozinka);
        List<Korisnik> korisnici = JDBCUtils.selectAllFromKorisnici();
        Server.SERVER.setKorisnici(korisnici);
        this.imeTextField.clear();
        this.prezimeTextField.clear();
        this.dateOfBirthPicker.setValue(LocalDate.now().plusYears(195));
        this.emailTextField.clear();
        this.adresaTextField.clear();
        this.lozinkaTextField.clear();
    }
}
