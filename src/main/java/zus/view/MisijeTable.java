package zus.view;

import javafx.collections.FXCollections;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import zus.model.Misija;

import java.util.List;

public class MisijeTable extends TableView<Misija> {
    public MisijeTable(List<Misija> values) {
        super(FXCollections.observableArrayList(values));

        TableColumn<Misija, String> tcnaziv = new TableColumn<>("Naziv");
        //TableColumn<Misija, String> tctip = new TableColumn<>("Tip");


        tcnaziv.setCellValueFactory(new PropertyValueFactory<>("naziv"));
        //tctip.setCellValueFactory(new PropertyValueFactory<>("tip"));


        super.getColumns().add(tcnaziv);
       // super.getColumns().add(tctip);
    }
}
