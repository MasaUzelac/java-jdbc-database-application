package zus.view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import zus.controller.RegistracijaAction;
import zus.controller.PasswordAction;


public class LoginView extends Stage {
    private final GridPane root = new GridPane();
    private Label lblRegistracija = new Label("Registracija");
    private GridPane gp = new GridPane();
    private Label lblime = new Label("Ime");
    private Label lblprezime = new Label("Prezime");
    private Label lbldatum_rodjenja = new Label("Datum rodjenja");
    private Label lblemail = new Label("Email");
    private Label lbladresa = new Label("Adresa");
    private Label lbllozinka = new Label("Lozinka");
    private Label lblprijava = new Label("Prijava");
    private Label lblemailprijava = new Label("Email");
    private Label lbllozinkaprijava = new Label("Lozinka");
    private TextField tfime = new TextField();
    private TextField tfprezime = new TextField();
    private DatePicker dpdatumrodjenja = new DatePicker();
    private TextField tfemail = new TextField();
    private TextField tfadresa = new TextField();
    private TextField tflozinka = new TextField();
    private TextField tfemailprijava = new TextField();
    private TextField tflozinkaprijava = new TextField();
    private Button btnprijava = new Button("Prijava");
    private Button btnregistracija = new Button("Registracija");
    private VBox vb = new VBox(15);
    private VBox vb1 = new VBox(15);
    public LoginView(){
        addElements();

        btnregistracija.setOnAction(new RegistracijaAction(tfime, tfprezime, dpdatumrodjenja, tfemail, tfadresa, tflozinka));
        btnprijava.setOnAction(new PasswordAction(tfemailprijava, tflozinkaprijava));

        super.setScene(new Scene(root));
    }
    private void addElements(){
        btnprijava.setStyle("-fx-background-color: pink; -fx-text-fill: white;");
        btnregistracija.setStyle("-fx-background-color: pink; -fx-text-fill: white;");

        gp.setAlignment(Pos.CENTER);
        gp.setHgap(10);
        gp.setVgap(10);
        gp.setPadding(new Insets(10, 10, 10, 10));

        gp.add(lblRegistracija, 0, 0, 2, 1);
        gp.add(lblime, 0, 1);
        gp.add(tfime, 1, 1);
        gp.add(lblprezime, 0, 2);
        gp.add(tfprezime, 1, 2);
        gp.add(lbldatum_rodjenja, 0, 3);
        gp.add(dpdatumrodjenja, 1, 3);
        gp.add(lblemail, 0, 4);
        gp.add(tfemail, 1, 4);
        gp.add(lbladresa, 0, 5);
        gp.add(tfadresa, 1, 5);
        gp.add(lbllozinka, 0, 6);
        gp.add(tflozinka, 1, 6);
        gp.add(btnregistracija, 1, 7);

        GridPane gpPrijava = new GridPane();
        gpPrijava.setAlignment(Pos.CENTER);
        gpPrijava.setHgap(10);
        gpPrijava.setVgap(10);
        gpPrijava.setPadding(new Insets(10, 10, 10, 10));

        gpPrijava.add(lblprijava, 0, 0, 2, 1);
        gpPrijava.add(lblemailprijava, 0, 1);
        gpPrijava.add(tfemailprijava, 1, 1);
        gpPrijava.add(lbllozinkaprijava, 0, 2);
        gpPrijava.add(tflozinkaprijava, 1, 2);
        gpPrijava.add(btnprijava, 1, 3);

        vb.setAlignment(Pos.CENTER);
        vb.getChildren().addAll(gp, gpPrijava);

        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(40, 30, 40, 30));
        root.getChildren().add(vb);
    }
}
