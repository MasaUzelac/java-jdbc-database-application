package zus.controller;

import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import zus.model.Korisnik;
import zus.model.utility.JDBCUtils;

import java.util.List;

//public class FilterControl implements EventHandler<ActionEvent> {
//
//    private final TextField firstNameTextField;
//    private final TextField lastNameTextField;
//    private final TextField yearTextField;
//
//    private final TableView<Korisnik> korisnikTableView;
//
//    public FilterControl(TextField firstNameTextField, TextField lastNameTextField, TextField yearTextField, TableView<Korisnik> personTableView) {
//        this.firstNameTextField = firstNameTextField;
//        this.lastNameTextField = lastNameTextField;
//        this.yearTextField = yearTextField;
//        this.korisnikTableView = personTableView;
//    }
//
//    @Override
//    public void handle(ActionEvent actionEvent) {
//        String firstName = this.firstNameTextField.getText().trim();
//        String lastName = this.lastNameTextField.getText().trim();
//        String year = this.yearTextField.getText().trim();
//        List<Korisnik> korisnici = JDBCUtils.selectAllFromKorisnici(ime, lastName, year);
//        this.korisnikTableView.setItems(FXCollections.observableArrayList(korisnici));
//        this.firstNameTextField.clear();
//        this.lastNameTextField.clear();
//        this.yearTextField.clear();
//    }
//}
