package zus.view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import zus.model.Planeta_satelit;
import zus.model.base.Server;

public class MainView extends Stage {

    private final GridPane root = new GridPane();

    private final TableView<Planeta_satelit> tvPlaneta = new PlanetaTable(Server.SERVER.getPlanete());

    private Button btndalje = new Button("Dalje");

    private Button btnkupi = new Button("Kupi");

    private Label lbldatum = new Label("Izaberi datum");
    private DatePicker dpdatum = new DatePicker();

    private Label lblvreme = new Label("Izaberi vreme");
    private TextField tfvreme = new TextField();

    private Label lbljososoba = new Label("Dodaj jos osoba");

    private Label lblime = new Label("Ime");
    private TextField tfime = new TextField();

    private Label lblprezime = new Label("Prezime");
    private TextField tfprezime = new TextField();

    private Label lblgodine = new Label("Godine");
    private TextField tfgodine = new TextField();

    private Button btndodaj = new Button("Dodaj osobu");

    public MainView() {
        addElements();
        setScene(new Scene(root, 900, 700));
        show();
    }


    private void addElements() {
        root.setPadding(new Insets(10));
        root.setHgap(10);
        root.setVgap(10);

        // TableView1
        root.add(tvPlaneta, 0, 0, 3, 2);

        // "Dalje" button
        HBox hboxDalje = new HBox(btndalje);
        hboxDalje.setAlignment(Pos.CENTER_RIGHT);
        root.add(hboxDalje, 3, 0);

        // "Choose where to live" label
//        Label lblChoose = new Label("Choose where to live");
//        root.add(lblChoose, 3, 1);

        // DatePicker
        VBox vbox = new VBox(10, lbldatum, dpdatum, lblvreme, tfvreme);
        root.add(vbox, 0, 2);

        // Time TextField
//        HBox hboxTime = new HBox(10, lblvreme, tfvreme);
//        root.add(hboxTime, 1, 2);

        // "Dodaj jos osoba" section
        VBox vboxAddPerson = new VBox(10, lbljososoba, lblime, tfime, lblprezime, tfprezime, lblgodine, tfgodine,  btndodaj);
        root.add(vboxAddPerson, 2, 2);

        // TableView2
        //root.add(tvFinal, 0, 3, 3, 2);w

        // "Kupi" button
        HBox hboxKupi = new HBox(btnkupi);
        hboxKupi.setAlignment(Pos.CENTER);
        root.add(hboxKupi, 3, 3);
    }


}
