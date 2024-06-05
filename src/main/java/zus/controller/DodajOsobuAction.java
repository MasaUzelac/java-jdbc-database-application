package zus.controller;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.control.TextField;
import zus.model.base.Server;
import zus.model.utility.JDBCUtils;
public class DodajOsobuAction implements EventHandler<ActionEvent> {
    private final TextField ime_osobe_tf;
    private final TextField prezime_osobe_tf;
    private final TextField godine_osobe_tf;

    public DodajOsobuAction(TextField ime_osobe_tf, TextField prezime_osobe_tf, TextField godine_osobe_tf) {
        this.ime_osobe_tf = ime_osobe_tf;
        this.prezime_osobe_tf = prezime_osobe_tf;
        this.godine_osobe_tf = godine_osobe_tf;
    }

    @Override
    public void handle(ActionEvent actionEvent) {
        String ime_osobe = this.ime_osobe_tf.getText().trim();
        String prezime_osobe = this.prezime_osobe_tf.getText().trim();
        int godine_osobe = Integer.parseInt(this.godine_osobe_tf.getText().trim());
        JDBCUtils.insertIntoOsoba(Server.SERVER.getKorisnik_id(),ime_osobe,prezime_osobe,godine_osobe);

        this.ime_osobe_tf.clear();
        this.prezime_osobe_tf.clear();
        this.godine_osobe_tf.clear();
    }
}
