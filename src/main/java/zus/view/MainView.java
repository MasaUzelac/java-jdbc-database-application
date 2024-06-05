package zus.view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import zus.controller.DaljeAction;
import zus.controller.DodajOsobuAction;
import zus.controller.KupiAction;
import zus.model.PlanetaMisija;
import zus.model.PlanetaObjekatPutovanje;
import zus.model.base.Server;

public class MainView extends Stage {
    private final GridPane root = new GridPane();
    private final TableView<PlanetaMisija> tvPlaneta = new PlanetaTable(Server.SERVER.getPlaneteMisije());
    private Button btndalje = new Button("Dalje");
    private Button btnkupi = new Button("Kupi");
    private Label lblPutovanje = new Label("Izaberi putovanje");
    private Label lbljososoba = new Label("Dodaj jos osoba");
    private Label lblime = new Label("Ime");
    private TextField tfime = new TextField();
    private Label lblprezime = new Label("Prezime");
    private TextField tfprezime = new TextField();
    private Label lblgodine = new Label("Godine");
    private TextField tfgodine = new TextField();
    private Button btndodaj = new Button("Dodaj osobu");
    private ComboBox cbStambObj = new ComboBox<>(Server.SERVER.getStambeniObjekti());
    private ComboBox cbPutovanje = new ComboBox(Server.SERVER.getPrevozi());
    private TableView<PlanetaObjekatPutovanje> tvFinal = new FinalTable(Server.SERVER.getPlaneteObjektiPutovanja());
    public MainView() {
        addElements();
        setScene(new Scene(root, 800, 600));
        show();
    }
    private void addElements() {
        root.setPadding(new Insets(10));
        root.setHgap(10);
        root.setVgap(10);

        tvPlaneta.setPrefSize(650,200);

        root.add(tvPlaneta, 0, 0, 3, 2);

        btndalje.setStyle("-fx-background-color: pink; -fx-text-fill: white;");
        btnkupi.setStyle("-fx-background-color: pink; -fx-text-fill: white;");
        btndodaj.setStyle("-fx-background-color: pink; -fx-text-fill: white;");

        HBox hboxDalje = new HBox(btndalje,cbStambObj);
        hboxDalje.setAlignment(Pos.CENTER_RIGHT);
        root.add(hboxDalje, 3, 0);

        btndalje.setOnAction(new DaljeAction(tvPlaneta));

        tvFinal.setItems(Server.SERVER.getPlaneteObjektiPutovanja());

        VBox vbox = new VBox(10, lblPutovanje, cbPutovanje);
        root.add(vbox, 0, 2);

        tvFinal.setPrefSize(400,150);

        btndodaj.setOnAction(new DodajOsobuAction(tfime,tfprezime,tfgodine));

        btnkupi.setOnAction(new KupiAction(cbStambObj,cbPutovanje,tvFinal));

        VBox vboxAddPerson = new VBox(10, lbljososoba, lblime, tfime, lblprezime, tfprezime, lblgodine, tfgodine,  btndodaj,btnkupi,tvFinal);
        root.add(vboxAddPerson, 2, 2);
    }
}
